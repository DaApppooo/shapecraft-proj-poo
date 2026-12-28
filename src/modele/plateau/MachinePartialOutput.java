package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachinePartialOutput extends Machine {
    public MachineMultiOutput main_machine;
    private Point sub_pos;
    
    public MachinePartialOutput(
        MachineMultiOutput main_machine,
        Direction dir,
        Point sub_pos,
        Point pos
    ) {
        super(false, true);
        this.main_machine = main_machine;
        this.sub_pos = sub_pos;
        this.pos = pos;
    }

    @Override
    public MachinePartialOutput reset_clone()
    {
        throw new RuntimeException("Partial machines should not be reset-cloned.");
    }

    @Override
    protected void update()
    {
        assert main_machine != null;
        IO.println("HUGHRFIOUGDOFIJGODIFJGODIFGJ");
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
