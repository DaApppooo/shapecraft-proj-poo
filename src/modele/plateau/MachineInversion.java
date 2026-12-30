package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineInversion extends Machine {

    public MachineInversion()
    {
        super(true, true);
    }

    @Override
    public MachineInversion reset_clone()
    {
        var res = new MachineInversion();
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
        System.out.println("Inversion %s".formatted(input.toString()));
        input.inversion();
        send(input);
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoRotation;
    }
}

