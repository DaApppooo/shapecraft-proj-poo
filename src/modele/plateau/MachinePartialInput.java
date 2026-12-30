package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachinePartialInput extends Machine
{
    public MachineMultiInput main_machine;
    private Point sub_pos;
    
    public MachinePartialInput(
        MachineMultiInput main_machine,
        Direction dir,
        Point sub_pos,
        Point pos
    ) {
        super(true, false);
        this.main_machine = main_machine;
        this.sub_pos = sub_pos;
        this.pos = pos;
        this.dir = dir;
    }

    @Override
    public MachinePartialInput reset_clone()
    {
        throw new RuntimeException("Partial machines should not be reset-cloned.");
    }
    
    @Override
    public Image get_current_image(VueControleur vc)
    {
        return main_machine.get_current_image(vc);
    }

    // Returns the size (x, y) without rotation
    @Override
    public Point draw_size()
    {
        return main_machine.draw_size();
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
}
