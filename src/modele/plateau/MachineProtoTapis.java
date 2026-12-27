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
public class MachineProtoTapis extends Machine<Item, Item, Item, Item> {

    public Direction input; // Can be different from this.dir
                            // if curved.

    public MachineProtoTapis() {
        super(2, 1, 1, Direction.North);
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
        Machine<?, ?, ?, ?> machine;
        do
        {
            case_ = plateau.caseALaPosition(p.offset(input.flip()));
            if (case_ == null)
                break;
            machine = case_.machine;
            if (machine == null)
                break;
            // For now we only manage 1 input and 1 output so we'll just use
            // index 0 for input and output without thinking.
            this.addInput(0, machine, 0);
        } while (false);

        // Check if self should connect with next
        case_ = plateau.caseALaPosition(p.offset(dir));
        if (case_ == null)
            return;
        machine = case_.machine;
        if (machine == null)
            return;
        // For now we only manage 1 input and 1 output so we'll just use
        // index 0 for input and output without thinking.
        machine.addInput(0, this, 0);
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
    protected void traiter(Item entree1, Item entree2) {
        if (entree1 != null)
            System.out.println("Tapis %s".formatted(entree1.toString()));
        sortie1(entree1);
        sortie2(entree2);
    }

    @Override
    public void draw(VueControleur vc, ImagePanel panel)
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
        panel.setRotation(rotation);
        panel.setBackground(ico);
        // var progress = 0.5f - (System.currentTimeMillis()/1000.0f)%1.f;
        // System.out.println("Progress: %f".formatted(progress));
        // panel.setOffset(dir.dx - progress * dir.dx, dir.dy - progress * dir.dy);
        panel.setShape((ItemShape)belt.getSortie1());
        panel.update(panel.getGraphics());
    }
}
