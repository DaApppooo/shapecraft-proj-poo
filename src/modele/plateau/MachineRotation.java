package modele.plateau;

import java.awt.Image;

import vuecontroleur.VueControleur;

public class MachineRotation extends Machine {

    public MachineRotation()
    {
        super(true, true);
    }

    @Override
    public MachineRotation reset_clone()
    {
        var res = new MachineRotation();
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
        input.rotate();
        send(input);
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoRotation;
    }
}
