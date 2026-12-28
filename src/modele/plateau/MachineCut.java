package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineCut extends Machine<ItemShape, Item, ItemShape, ItemShape> {
    public MachinePartialOutput twin;
    
    public MachineCut()
    {
        super(2, 1, 2, Direction.North);
        this.twin = null;
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        Point partial_pos = p.offset(dir.turnClockwise());
        twin = new MachinePartialOutput(this, dir, new Point(1, 0), partial_pos);
        plateau.setMachine(partial_pos.x, partial_pos.y, twin);
        super.setup(p, plateau);
    }

    @Override
    public MachineCut reset_clone()
    {
        var res = new MachineCut();
        res.dir = dir;
        return res;
    }

    @Override
    protected void traiter(ItemShape entree1, Item entree2)
    {
        if (entree1 == null)
            return;
        if (entree2 == null)
            return;
        IO.println("Cut %s".formatted(entree1.toString()));
        if (twin.bufferEntree2.size() < twin.tailleBuffer)
            twin.bufferEntree2.add(entree1.cut());
        else
            return;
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
