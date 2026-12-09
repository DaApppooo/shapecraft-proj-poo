package modele.plateau;

import modele.item.Item;
import modele.item.ItemChaine;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineGeneratrice extends Machine<Item, Item, Item, Item> {
    public Item gisement;
    
    public MachineGeneratrice(
            int tailleBuffer,
            Direction dir,
            Item gisement
    ) {
        super(tailleBuffer, 0, 1, dir);
        this.gisement = gisement;
    }

    @Override
    protected void traiter(Item entree1, Item entree2) {
        System.out.println("Génération d'un " + gisement.toString());
        sortie1(gisement.clone());
    }
    
    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(vc.icoGeneratrice);
        panel.setRotation(dir.getAngle());
    }
}
