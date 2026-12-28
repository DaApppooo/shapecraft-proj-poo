package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineStack extends Machine<ItemShape, ItemShape, ItemShape, Item> {
    public MachinePartialInput twin;
    
    public MachineStack()
    {
        super(2, 2, 1, Direction.North);
        this.twin = null;
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        Point partial_pos = p.offset(dir.turnClockwise());
        twin = new MachinePartialInput(this, dir, new Point(1, 0), partial_pos);
        plateau.setMachine(partial_pos.x, partial_pos.y, twin);
        super.setup(p, plateau);
    }

    @Override
    public MachineStack reset_clone()
    {
        var res = new MachineStack();
        res.dir = dir;
        return res;
    }

    @Override
    protected void traiter(ItemShape entree1, ItemShape entree2)
    {
        if (entree1 == null)
            return;
        if (entree2 == null)
            return;
        IO.println("Stack %s, %s".formatted(entree1.toString(), entree2.toString()));
        entree1.stack(entree2);
        sortie1(entree1);
    }
    
    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(vc.icoStack);
        panel.setRotation(dir.getAngle());
    }

    // Returns the size (x, y) without rotation
    @Override
    public Point draw_size()
    {
        return new Point(2, 1);
    }

    @Override
    public void remove(Plateau p)
    {
        p.removeMachineRaw(twin);
    }
}
