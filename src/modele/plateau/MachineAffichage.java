package modele.plateau;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineAffichage<T extends Item> extends Machine<T, Item, T, Item> {

    public MachineAffichage() {
        super(1, 1, 1, Direction.North);
    }

    @Override
    public MachineAffichage<T> reset_clone()
    {
        var res = new MachineAffichage<T>();
        res.dir = dir;
        return res;
    }
    
    @Override
    protected void traiter(T entree1, Item entree2) {
        if (entree1 == null)
            return;
        System.out.println(entree1.toString());
        sortie1(entree1);
    }
    
    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        Item resultat = getSortie1();
        if (resultat != null) {
            panel.setTexte(resultat.toString());
        } else {
            panel.setTexte("");
        }
    }
}
