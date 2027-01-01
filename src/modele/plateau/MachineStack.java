package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineStack extends MachineMultiInput {
    
    public MachineStack()
    {
        super(1, true);
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        Point partial_pos = p.offset(dir.turnClockwise());
        spawn_partial(plateau, 0, new Point(1, 0), partial_pos);
        super.setup(p, plateau);
    }

    @Override
    public MachineStack reset_clone()
    {
        var res = new MachineStack();
        res.dir = dir;
        return res;
    }

    @Override
    public void update()
    {
        super.update();
        if (!check_input() || !can_send())
            return;
        var inp1 = poll_input(0);
        var inp2 = poll_input(1);
        inp1.stack(inp2);
        send(inp1);
    }

    // Returns the size (x, y) without rotation
    @Override
    public Point draw_size()
    {
        return new Point(2, 1);
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        // return vc.icoStack;
        throw new UnsupportedOperationException("MachineStack was removed because it's useless.");
    }
}
