package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineCut extends MachineMultiOutput {
    
    public MachineCut()
    {
        super(true, 1);
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        super.setup(p, plateau);
        spawn_partial(plateau, 0, new Point(1, 0), p.offset(dir.turnClockwise()));
    }

    @Override
    public MachineCut reset_clone()
    {
        var res = new MachineCut();
        res.dir = dir;
        return res;
    }

    @Override
    public void update()
    {
        super.update();
        if (!check_input() || !can_send())
            return;
        var input = poll_input();
        IO.println("Cut %s".formatted(input.toString()));
        send(1, input.cut());
        send(0, input);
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
        return vc.icoCut;
    }
}
