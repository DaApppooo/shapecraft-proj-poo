package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachinePartialInput extends Machine<ItemShape, Item, Item, Item> {
    public Machine<ItemShape, ItemShape, ?, ?> main_machine;
    private Point sub_pos;
    
    public MachinePartialInput(
        Machine<ItemShape, ItemShape, ?, ?> main_machine,
        Direction dir,
        Point sub_pos,
        Point pos
    ) {
        super(2, 1, 0, dir);
        this.main_machine = main_machine;
        this.sub_pos = sub_pos;
        this.pos = pos;
    }

    @Override
    public MachinePartialInput reset_clone()
    {
        throw new RuntimeException("Partial machines should not be reset-cloned.");
    }

    @Override
    protected void traiter(ItemShape entree1, Item entree2)
    {
        assert main_machine != null;
        if (entree1 == null)
            return;
        IO.println("PartialInput %s".formatted(entree1.toString()));
        if (main_machine.bufferEntree2.size() < main_machine.tailleBuffer)
            main_machine.bufferEntree2.add(entree1);
    }
    
    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(vc.icoStack);
        panel.setOffset(-1, 0);
        panel.setRotation(dir.getAngle());
    }

    // Returns the size (x, y) without rotation
    @Override
    public Point draw_size()
    {
        return new Point(2, 1);
    }

    @Override
    public Point draw_sub_pos()
    {
        return sub_pos;
    }

    @Override
    public void remove(Plateau p)
    {
        p.removeMachineRaw(main_machine);
    }

    @Override
    public void executer()
    {
        super.executer();
    }
}
