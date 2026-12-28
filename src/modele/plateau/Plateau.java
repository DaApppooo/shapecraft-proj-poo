/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele.plateau;



import modele.item.Color;
import modele.item.ItemColor;
import modele.item.ItemShape;

import java.util.HashMap;
import java.util.Observable;


public class Plateau extends Observable implements Runnable {

    public static final int SIZE_X = 16;
    public static final int SIZE_Y = 16;
    int db = 0;


    private HashMap<Case, Point> map = new HashMap<Case, Point>(); // permet de récupérer la position d'une case à partir de sa référence
    private Case[][] grilleCases = new Case[SIZE_X][SIZE_Y]; // permet de récupérer une case à partir de ses coordonnées

    public Plateau() {
        initPlateauVide();
    }

    public Case[][] getCases() {
        return grilleCases;
    }

    public Case getCase(Case source, Direction d) {
        Point p = map.get(source);
        return caseALaPosition(new Point(p.offset(d)));
    }

    private void initPlateauVide()
    {
        for (int x = 0; x < SIZE_X; x++) {
            for (int y = 0; y < SIZE_Y; y++) {
                grilleCases[x][y] = new Case(this);
                map.put(grilleCases[x][y], new Point(x, y));
                var cx = x - SIZE_X/2; // centered x (where 0 is center)
                var cy = y - SIZE_X/2; // centered y (where 0 is center)
                if (cx * cy >= (SIZE_X - 4))
                {
                    if (x >= y)
                        grilleCases[x][y].gisement = new ItemShape("Ow------");
                    else
                        grilleCases[x][y].gisement = new ItemShape("Cg------");
                }
                else if (-cx * cy >= (SIZE_X - 4))
                {
                    if (x >= y)
                        grilleCases[x][y].gisement = new ItemShape("Cr------");
                    else
                        grilleCases[x][y].gisement = new ItemShape("Cb------");
                }
            }
        }
    }

    public void removeMachine(Point p)
    {
        if (grilleCases[p.x][p.y].machine != null)
        {
            grilleCases[p.x][p.y].machine.remove(this);
            grilleCases[p.x][p.y].machine = null;
        }
    }
    public void removeMachine(Machine<?, ?, ?, ?> m)
    { removeMachine(m.pos); }

    // Doesn't call `remove` for the given machine (to avoid infinite recursion)
    public void removeMachineRaw(Machine<?, ?, ?, ?> m)
    {
        Point p = m.pos;
        if (grilleCases[p.x][p.y].getMachine() != null)
        {
            grilleCases[p.x][p.y].setMachine(null);
        }
    }
    

    public void setMachine(int x, int y, Machine<?, ?, ?, ?> m) {
        if (m.getClass().getName() == "modele.plateau.MachinePartialInput")
        {
            db++;
            if (db == 2)
            {
                db = 0;
                return;
            }
        }
        if (grilleCases[x][y].machine != null)
        {
            grilleCases[x][y].machine.remove(this);
        }
        grilleCases[x][y].setMachine(m);
        setChanged();
        notifyObservers();
        m.pos = new Point(x, y);
        m.setup(new Point(x, y), this);
        IO.println("Placed '%s' at (%d, %d)".formatted(m.getClass().getName(), x, y));
    }


    /**
     * Indique si p est contenu dans la grille
     */
    private boolean contenuDansGrille(Point p) {
        return p.x >= 0 && p.x < SIZE_X && p.y >= 0 && p.y < SIZE_Y;
    }

    public Case caseALaPosition(Point p) {
        Case retour = null;

        if (contenuDansGrille(p)) {
            retour = grilleCases[p.x][p.y];
        }
        return retour;
    }

    @Override
    public void run() {
        for (int x = 0; x < SIZE_X; x++) {
            for (int y = 0; y < SIZE_Y; y++) {
                Case c = grilleCases[x][y];
                if (c.getMachine() != null) {
                    c.getMachine().executer();
                }
            }
        }
        setChanged();
        notifyObservers();
    }
}