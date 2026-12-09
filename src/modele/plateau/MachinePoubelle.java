package modele.plateau;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachinePoubelle<T extends Item> extends Machine<T, Item, Item, Item> {

    public MachinePoubelle(int tailleBuffer, Direction dir) {
        super(tailleBuffer, 1, 0, dir);
    }

    @Override
    protected void traiter(T entree1, Item entree2) {
        if (entree1 == null)
            return;
        System.out.println("Destruction de " + entree1.toString());
        sortie1(entree1);
        sortie2(entree2);
    }


    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(vc.icoPoubelle);
        panel.setRotation(dir.getAngle());
    }
}
