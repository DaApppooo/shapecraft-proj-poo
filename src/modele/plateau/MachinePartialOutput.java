package modele.plateau;

import java.awt.Image;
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
        this.dir = dir;
    }

    @Override
    public MachinePartialOutput reset_clone()
    {
        throw new RuntimeException("Partial machines should not be reset-cloned.");
    }

    // Literally does nothing except present its output.
    @Override
    public void update()
    { }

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

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return main_machine.get_current_image(vc);
    }
}
