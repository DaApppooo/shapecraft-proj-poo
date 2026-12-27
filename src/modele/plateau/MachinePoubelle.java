package modele.plateau;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachinePoubelle<T extends Item> extends Machine<T, Item, Item, Item> {

    public MachinePoubelle() {
        super(2, 1, 0, Direction.North);
    }

    @Override
    public MachinePoubelle<T> reset_clone()
    {
        var res = new MachinePoubelle<T>();
        res.dir = dir;
        return res;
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
