package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineTapis extends Machine {

    public Direction input; // Can be different from this.dir
                            // if curved.
    private Item draw_buffer;

    public MachineTapis() {
        super(true, true);
        this.input = Direction.North;
    }

    public static MachineTapis new_turn_left()
    {
        var res = new MachineTapis();
        res.dir = Direction.West;
        return res;
    }

    public static MachineTapis new_turn_right()
    {
        var res = new MachineTapis();
        res.dir = Direction.East;
        return res;
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        Case case_;
        Machine machine;
        do
        {
            case_ = plateau.caseALaPosition(p.offset(input.flip()));
            if (case_ == null)
                break;
            machine = case_.machine;
            if (machine == null)
                break;
            if (!machine.has_output)
                break;
            // For now we only manage 1 input and 1 output so we'll just use
            // index 0 for input and output without thinking.
            this.connect_input(machine);
        } while (false);

        do
        {
            // Check if self should connect with next
            case_ = plateau.caseALaPosition(p.offset(dir));
            if (case_ == null)
                return;
            machine = case_.machine;
            if (machine == null)
                return;
            if (!machine.has_input)
                break;
            // For now we only manage 1 input and 1 output so we'll just use
            // index 0 for input and output without thinking.
            machine.connect_input(this);
        } while (false);
    }

    @Override
    public MachineTapis reset_clone()
    {
        var res = new MachineTapis();
        res.dir = dir;
        res.input = input;
        return res;
    }

    @Override
    public Direction input_dir()
    {
        return input;
    }

    @Override
    public void set_global_orient(Direction d)
    {
        final int delta = ((input.asIndex() - dir.asIndex()) + 4) % 4;
        dir = d;
        input = Direction.fromIndex((dir.asIndex() + delta)%4);
    }

    @Override
    public void update()
    {
        super.update();
        if (check_input() && can_send())
            draw_buffer = poll_input();
    }

    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        super.draw(vc, panel);
        if (output_buffer == null)
            panel.setShape(draw_buffer);
        else
            panel.setShape(output_buffer);
        panel.update(panel.getGraphics());
        if (can_send())
        {
            send(draw_buffer);
            draw_buffer = null;
            update();
        }
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        Image ico;
        var belt = this;
        if (belt.input != belt.dir)
        { // Curved belt
            if (belt.input.turnClockwise() == belt.dir)
            {
                int image_index = (int)(System.currentTimeMillis()/100)%(vc.icosBeltRight.length);
                ico = vc.icosBeltRight[image_index];
            }
            else if (belt.input.turnAnticlockwise() == belt.dir)
            {
                int image_index = (int)(System.currentTimeMillis()/100)%(vc.icosBeltLeft.length);
                ico = vc.icosBeltLeft[image_index];
            }
            else
                throw new RuntimeException("A belt cannot do a 180 degree turn.");
        }
        else
        {
            int image_index = (int)(System.currentTimeMillis()/100)%(vc.icosBeltStraight.length);
            ico = vc.icosBeltStraight[image_index];
        }
        return ico;
    }
}
