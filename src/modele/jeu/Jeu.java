package modele.jeu;

import modele.plateau.*;

import java.lang.reflect.InvocationTargetException;

import modele.item.ItemChaine;

public class Jeu extends Thread{
    private Plateau plateau;
    public Machine selected_machine;
    public Direction selected_orient;

    public Jeu()
    {
        selected_machine = null;

        plateau = new Plateau();

        start();
    }

    public Plateau getPlateau()
    {
        return plateau;
    }

    public Machine getSelectedMachine()
    {
        return selected_machine;
    }

    /** Appelée par le contrôleur lors d'un clic sur la case (x, y) de la grille */
    public void press(int x, int y)
    {
        if (selected_machine != null)
        {
            plateau.setMachine(x, y, selected_machine.reset_clone());
            var p = new Point(x, y);
            plateau.caseALaPosition(p).getMachine().setup(p, plateau);
        }
    }

    /** Appelée par le contrôleur lorsque la souris, bouton enfoncé, entre dans la case (x, y) */
    public void slide(int x, int y)
    {
        System.out.println("glisser case : " + x + ", " + y);
    }

    /** Appelée par le contrôleur lors d'un clic sur un bouton du panneau de machines */
    public void choisirMachine(Machine classeMachine)
    {
        System.out.println("machine choisie : " + classeMachine.getClass().getSimpleName());
        selected_machine = classeMachine;
    }

    public void run()
    {
        jouerPartie();
    }

    public void jouerPartie()
    {
        while(true) {
            try {
                plateau.run();
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


}
