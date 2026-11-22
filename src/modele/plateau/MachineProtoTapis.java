package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;

/**
 * Prototype de tapis : ne fait rien, présente simplement en sortie
 * l'ItemShape reçu à la construction (pour visualiser son rendu).
 */
public class MachineProtoTapis extends Machine<Item, Item, Item, Item> {

    public Direction input; // Can be different from this.dir
                            // if curved.

    public MachineProtoTapis(ItemShape item, Direction input, Direction output) {
        super(1, 0, 1, output);
        this.input = input;
        sortie1(item);
    }

    @Override
    public Direction input_dir()
    {
        return input;
    }

    @Override
    protected void traiter(Item entree1, Item entree2) {
        sortie1(entree1);
    }
}
