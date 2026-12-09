package modele.jeu;

import modele.plateau.*;

import java.lang.reflect.InvocationTargetException;

import modele.item.ItemChaine;

public class Jeu extends Thread{
    private Plateau plateau;
    public Class<? extends Machine> selected_machine;
    public Direction selected_orient;

    public Jeu() {
        selected_machine = null;
        selected_orient = Direction.North;

        plateau = new Plateau();

        var gen = new MachineGeneratrice();
        var aff = new MachineProtoTapis();
        var poub = new MachinePoubelle<ItemChaine>();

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

    public Machine<?, ?, ?, ?> getSelectedMachine(){
        try {
            var machine = selected_machine.getConstructor().newInstance();
            machine.dir = selected_orient;
            return machine;
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                | InvocationTargetException | NoSuchMethodException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return null;
    }

    /** Appelée par le contrôleur lors d'un clic sur la case (x, y) de la grille */
    public void press(int x, int y) {
        if (selected_machine != null)
        {
            try {
                plateau.setMachine(x, y, selected_machine.getConstructor().newInstance());
            } catch (InstantiationException | IllegalAccessException | IllegalArgumentException
                    | InvocationTargetException | NoSuchMethodException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            var p = new Point(x, y);
            plateau.caseALaPosition(p).getMachine().setup(p, plateau);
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
