package modele.plateau;

import modele.item.Item;
import modele.item.ItemChaine;

public class MachineGeneratrice extends Machine<Item, Item, Item, Item> {
    Item gisement;

    public MachineGeneratrice(int tailleBuffer, Direction dir) {
        super(tailleBuffer, 0, 1, dir);
    }

    @Override
    protected void traiter(Item entree1, Item entree2) {
        System.out.println("Génération d'un " + gisement.toString());
        sortie1(gisement.clone());
    }
}
