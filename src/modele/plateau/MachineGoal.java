package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

public class MachineGoal extends Machine {
    private Item goal_item;
    private int count;
    private int status;

    public MachineGoal(Item goal_item, int count)
    {
        super(true, false);
        this.goal_item = goal_item;
        this.count = count;
        this.status = 0;
    }

    @Override
    public void update()
    {
        super.update();
        if (check_input())
        {
            var inp = poll_input();
            if (inp.equals(goal_item) && status < count)
                status++;
        }
    }

    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        super.draw(vc, panel);
        panel.setTexte("%d/%d".formatted(status, count));
        panel.setShape(goal_item);
    }

    @Override
    public Image get_current_image(VueControleur vc)
    {
        return vc.icoGoal;
    }

    @Override
    public Machine reset_clone()
    {
        throw new UnsupportedOperationException("You cannot spawn a MachineGoal.");
    }
}
