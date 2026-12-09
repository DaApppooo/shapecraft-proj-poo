package modele.plateau;

import java.awt.Image;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

/**
 * Prototype de tapis : ne fait rien, présente simplement en sortie
 * l'ItemShape reçu à la construction (pour visualiser son rendu).
 */
public class MachineProtoTapis extends Machine<Item, Item, Item, Item> {

    public Direction input; // Can be different from this.dir
                            // if curved.

    public MachineProtoTapis() {
        super(2, 1, 1, Direction.North);
        this.input = Direction.North;
    }

    @Override
    public Direction input_dir()
    {
        return input;
    }

    @Override
    protected void traiter(Item entree1, Item entree2) {
        if (entree1 != null)
            System.out.println("Tapis %s".formatted(entree1.toString()));
        sortie1(entree1);
        sortie2(entree2);
    }

    @Override
    public void draw(VueControleur vc, ImagePanel panel)
    {
        Image ico;
        var belt = this;
        double rotation = belt.input.getAngle();
        if (belt.input != belt.dir)
        { // Curved belt
            if (belt.input.turnClockwise() == belt.dir)
            {
                int image_index = (int)(System.currentTimeMillis()/1000)%(vc.icosBeltRight.length);
                ico = vc.icosBeltRight[image_index];
            }
            else if (belt.input.turnAnticlockwise() == belt.dir)
            {
                int image_index = (int)(System.currentTimeMillis()/1000)%(vc.icosBeltLeft.length);
                ico = vc.icosBeltLeft[image_index];
            }
            else
                throw new RuntimeException("A belt cannot do a 180 degree turn.");
        }
        else
        {
            int image_index = (int)(System.currentTimeMillis()/1000)%(vc.icosBeltStraight.length);
            ico = vc.icosBeltStraight[image_index];
        }
        panel.setRotation(rotation);
        panel.setBackground(ico);
        // var progress = 0.5f - (System.currentTimeMillis()/1000.0f)%1.f;
        // System.out.println("Progress: %f".formatted(progress));
        // panel.setOffset(dir.dx - progress * dir.dx, dir.dy - progress * dir.dy);
        panel.setShape((ItemShape)belt.getSortie1());
        panel.update(panel.getGraphics());
    }
}
