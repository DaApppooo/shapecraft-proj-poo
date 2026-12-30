package modele.plateau;

import modele.item.Item;
import modele.item.ItemShape;
import vuecontroleur.ImagePanel;
import vuecontroleur.VueControleur;

import javax.swing.text.Position;

import java.awt.Image;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.function.Function;

/**
 * Une machine universelle, paramétrée par les types d'Item qu'elle
 * attend sur ses deux entrées (E1, E2) et produit sur ses deux sorties
 * (S1, S2) au plus. Une machine ayant moins de deux entrées ou de deux
 * sorties laisse simplement Item comme paramètre pour l'entrée ou la
 * sortie inutilisée.
 *
 * Le nombre d'entrées et le nombre de sorties sont fixés à la
 * construction. Chaque entrée dispose d'un buffer (une file de taille
 * tailleBuffer) ; chaque sortie dispose d'un emplacement de taille 1 (un
 * Item, ou rien si vide).
 *
 * executer() réalise un pas de simulation en trois temps :
 *  1. on tire, pour chaque entrée connectée, l'item prêt chez la machine
 *     amont vers son propre buffer d'entrée, s'il y a de la place ;
 *  2. on vérifie que toutes les sorties utilisées sont libres et que
 *     tous les buffers d'entrée utilisés contiennent au moins un item ;
 *  3. si c'est le cas, on consomme un item par entrée, on appelle
 *     traiter(), et on dépose le résultat dans les buffers de sortie.
 *
 * Toute machine concrète (génératrice, concaténatrice, poubelle, ...)
 * ne définit que traiter(E1, E2) : void, en déposant son résultat via
 * sortie1()/sortie2() ; executer() est entièrement générique et commun
 * à toutes les machines.
 */
public abstract class Machine {

    private Machine input_machine;

    // MAIN BUFFERS
    protected ItemShape input_buffer;
    protected ItemShape output_buffer;
    public boolean has_input;
    public boolean has_output;

    public Point pos;
    public Direction dir;

    public Machine(boolean has_input, boolean has_output) {
        this.has_input = has_input;
        this.has_output = has_output;
        this.dir = Direction.North;
    }
    
    abstract public Machine reset_clone();

    public void setup(Point p, Plateau plateau)
    {
        Case case_;
        Machine machine;
        while (has_input)
        {
            case_ = plateau.caseALaPosition(p.offset(dir.flip()));
            if (case_ == null)
                break;
            machine = case_.machine;
            if (machine == null)
                break;
            if (!machine.has_output)
                break;
            this.connect_input(machine);
            break;
        }

        while (has_output)
        {
            // Check if self should connect with next
            case_ = plateau.caseALaPosition(p.offset(dir));
            if (case_ == null)
                break;
            machine = case_.machine;
            if (machine == null)
                break;
            if (!machine.has_input)
                break;
            machine.connect_input(this);
            break;
        }
    }

    public Direction input_dir()
    {
        return dir;
    }

    // Used to turn the whole machine.
    // If an additional element of orientation exists (ex: belts)
    // this method must be overriden.
    public void set_global_orient(Direction d)
    {
        dir = d;
    }

    /** Connecte le buffer d'entrée idBufferEntree (0 ou 1) de this au buffer de sortie idBufferSortieAmont (0 ou 1) de machineAmont. */
    public void connect_input(Machine input_machine) {
        assert dir == input_machine.input_dir();
        System.out.println(String.format("%s -> %s", input_machine.getClass().getName(), getClass().getName()));
        this.input_machine = input_machine;
    }

    // Try putting item in machine. If fails, returns false, otherwise returns true.
    public boolean put(ItemShape item)
    {
        if (has_input && input_buffer == null)
        {
            input_buffer = item;
            return true;
        }
        return false;
    }

    // Just checks if there's something in the input buffer.
    public boolean check_input()
    {
        return has_input && input_buffer != null;
    }
    
    // Retrieve the value from the input buffer and empty that buffer.
    public ItemShape poll_input()
    {
        assert has_input;
        var res = input_buffer;
        input_buffer = null;
        return res;
    }

    // If the input should not be taken out from the input buffer, you can put it back.
    public void put_back(ItemShape item)
    {
        assert has_input;
        input_buffer = item;
    }

    // Checks if the output buffer is empty.
    public boolean can_send()
    {
        assert has_output;
        return output_buffer == null;
    }

    // Moves `item` into the output buffer.
    public void send(ItemShape item)
    {
        assert has_output;
        output_buffer = item;
    }
    
    // The default only retrieves the value from the previous machine if there's any.
    public void update()
    {
        if (
            input_buffer == null
        &&  input_machine != null
        &&  input_machine.output_buffer != null
        ) {
            assert input_machine.has_output;
            input_buffer = input_machine.output_buffer;
            input_machine.output_buffer = null;
        }
    }
    
    // Returns the size (w, h) without rotation (the unit is 'grid cells')
    public Point draw_size()
    {
        return new Point(1, 1);
    }
    public Point draw_sub_pos()
    {
        return new Point(0, 0);
    }

    abstract public Image get_current_image(VueControleur vc);

    public void draw(VueControleur vc, ImagePanel panel)
    {
        panel.setBackground(get_current_image(vc));
        panel.setRotation(dir.getAngle());
    }

    // Called when replaced by another machine or removed from the map.
    // Mostly used to manage partial machines.
    public void remove(Plateau p)
    { }
}
