package modele.plateau;

import java.awt.Image;

import vuecontroleur.VueControleur;

public class MachineConcat extends MachineMultiInput {

    public MachineConcat()
    {
        super(1, true);
    }

    @Override
    public void setup(Point p, Plateau plateau)
    {
        Point partial_pos = p.offset(dir.turnClockwise());
        spawn_partial(plateau, 0, new Point(1, 0), partial_pos);
        super.setup(p, plateau);
    }

    @Override
    public MachineConcat reset_clone()
    {
        var res = new MachineConcat();
        res.dir = dir;
        return res;
    }

    @Override
    public void update()
    {
        super.update();
        if (!check_input() || !can_send())
            return;
        var inp1 = poll_input(0);
        var inp2 = poll_input(1);
        System.out.println("Concat %s + %s".formatted(inp1.toString(), inp2.toString()));
        if (inp1.concat(inp2))
            send(inp1);
        else
        {
            put_back(0, inp1);
            put_back(1, inp2);
        }
    }
    
    // Returns the size (x, y) without rotation
    @Override
    public Point draw_size()
    {
        return new Point(2, 1);
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoMixer;
    }
}

