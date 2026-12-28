package modele.plateau;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineGeneratrice extends Machine<Item, Item, Item, Item> {
    public Item gisement;
    
    public MachineGeneratrice() {
        super(2, 0, 1, Direction.North);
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
            gisement = case_.gisement;
            System.out.println(String.format("MachineGen posee sur %s", gisement.toString()));
        }
    }

    @Override
    protected void traiter(Item entree1, Item entree2) {
        if (gisement == null)
            return;
        if (sortie1(gisement.clone()))
            System.out.println("Génération d'un " + gisement.toString());
    }
    
    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(vc.icoGeneratrice);
        panel.setRotation(dir.getAngle());
    }
}
