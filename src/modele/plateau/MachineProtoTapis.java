package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

/**
 * Prototype de tapis : ne fait rien, présente simplement en sortie
 * l'ItemShape reçu à la construction (pour visualiser son rendu).
 */
public class MachineProtoTapis extends Machine {

    public Direction input; // Can be different from this.dir
                            // if curved.

    public MachineProtoTapis() {
        super(true, true);
        this.input = Direction.North;
    }

    public static MachineProtoTapis new_turn_left()
    {
        var res = new MachineProtoTapis();
        res.dir = Direction.West;
        return res;
    }

    public static MachineProtoTapis new_turn_right()
    {
        var res = new MachineProtoTapis();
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
    public MachineProtoTapis reset_clone()
    {
        var res = new MachineProtoTapis();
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
            send(poll_input());
    }

    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        super.draw(vc, panel);
        panel.setShape(output_buffer);
        panel.update(panel.getGraphics());
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        Image ico;
        var belt = this;
        double rotation = belt.input.getAngle();
        if (belt.input != belt.dir)
        { // Curved belt
            if (belt.input.turnClockwise() == belt.dir)
            {
                int image_index = (int)(System.currentTimeMillis()/1000)%(vc.icosBeltRight.length);
                ico = vc.icosBeltRight[image_index];
            }
            else if (belt.input.turnAnticlockwise() == belt.dir)
            {
                int image_index = (int)(System.currentTimeMillis()/1000)%(vc.icosBeltLeft.length);
                ico = vc.icosBeltLeft[image_index];
            }
            else
                throw new RuntimeException("A belt cannot do a 180 degree turn.");
        }
        else
        {
            int image_index = (int)(System.currentTimeMillis()/1000)%(vc.icosBeltStraight.length);
            ico = vc.icosBeltStraight[image_index];
        }
        return ico;
    }
}
