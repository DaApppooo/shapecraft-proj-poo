package modele.jeu;

import modele.plateau.*;

import java.lang.reflect.InvocationTargetException;

import modele.item.ItemChaine;

public class Jeu extends Thread{
    private Plateau plateau;
    private Class<? extends Machine> selected_machine;

    public Jeu() {
        selected_machine = null;

        plateau = new Plateau();

        MachineGeneratrice gen = new MachineGeneratrice(4, Direction.East, new ItemChaine("Hello world !"));
        MachineProtoTapis aff = new MachineProtoTapis(null, Direction.East, Direction.East);
        MachinePoubelle<ItemChaine> poub = new MachinePoubelle<ItemChaine>(4, Direction.East);

        aff.addInput(0, gen, 0);
        poub.addInput(0, aff, 0);

        plateau.setMachine(1, 1, gen);
        plateau.setMachine(2, 1, aff);
        plateau.setMachine(3, 1, poub);

        start();
    }

    public Plateau getPlateau() {
        return plateau;
    }


    /** Appelée par le contrôleur lors d'un clic sur la case (x, y) de la grille */
    public void press(int x, int y) {
        System.out.println("clic case : " + x + ", " + y);
        if (selected_machine != null)
        {
            try {
                plateau.setMachine(x, y, selected_machine.getConstructor().newInstance());
            } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                    | InvocationTargetException | NoSuchMethodException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

    /** Appelée par le contrôleur lorsque la souris, bouton enfoncé, entre dans la case (x, y) */
    public void slide(int x, int y) {
        System.out.println("glisser case : " + x + ", " + y);
    }

    /** Appelée par le contrôleur lors d'un clic sur un bouton du panneau de machines */
    public void choisirMachine(Class<? extends Machine> classeMachine) {
        System.out.println("machine choisie : " + classeMachine.getSimpleName());
        selected_machine = classeMachine;
    }


    public void run() {
        jouerPartie();
    }

    public void jouerPartie() {

        while(true) {
            try {
                plateau.run();
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

    }


}
