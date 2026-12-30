package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachinePoubelle extends Machine {

    public MachinePoubelle()
    {
        super(true, false);
    }

    @Override
    public MachinePoubelle reset_clone()
    {
        var res = new MachinePoubelle();
        res.dir = dir;
        return res;
    }

    @Override
    public void update()
    {
        super.update();
        if (check_input())
            poll_input();
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoPoubelle;
    }
}
