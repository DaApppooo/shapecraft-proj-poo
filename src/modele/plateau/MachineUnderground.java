package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineUnderground extends MachineMultiOutput
{
    public MachineUnderground() {
        super(true, 1);
        this.has_output = false; // Technically just one output
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        spawn_partial(plateau, 0, new Point(1, 0), p.offset(dir).offset(dir));
        super.setup(p, plateau);
    }

    @Override
    public MachineUnderground reset_clone()
    {
        var res = new MachineUnderground();
        res.dir = dir;
        return res;
    }

    @Override
    public void update()
    {
        super.update();
        if (check_input() && can_send())
            send(1, poll_input());
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoUnderground;
    }
}
