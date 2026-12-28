package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineGeneratrice extends Machine {
    public ItemShape gisement;
    
    public MachineGeneratrice()
    {
        super(false, true);
    }

    @Override
    public MachineGeneratrice reset_clone()
    {
        var res = new MachineGeneratrice();
        res.dir = dir;
        return res;
    }

    @Override
    public void setup(Point p, Plateau plat)
    {
        super.setup(p, plat);
        var case_ = plat.caseALaPosition(p);
        if (case_.gisement != null)
        {
            gisement = (ItemShape)case_.gisement;
            System.out.println(String.format("MachineGen posee sur %s", gisement.toString()));
        }
    }

    @Override
    public void update()
    {
        super.update();
        if (gisement == null)
            return;
        if (can_send())
        {
            send(gisement.clone());
            System.out.println("Génération d'un " + gisement.toString());
        }
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoGeneratrice;
    }
}
