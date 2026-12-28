package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineRotation extends Machine<ItemShape, Item, ItemShape, Item> {

    public MachineRotation()
    {
        super(1, 1, 1, Direction.North);
    }

    @Override
    public MachineRotation reset_clone()
    {
        var res = new MachineRotation();
        res.dir = dir;
        return res;
    }
    
    @Override
    protected void traiter(ItemShape entree1, Item entree2) {
        if (entree1 == null)
            return;
        System.out.println("Rotation %s".formatted(entree1.toString()));
        entree1.rotate();
        sortie1(entree1);
    }
    
    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(vc.icoRotation);
        panel.setRotation(dir.getAngle());
    }
}
