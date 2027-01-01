package vuecontroleur;

//import java.awt.*;
import java.awt.Image;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;

import modele.item.Item;
import modele.jeu.Jeu;
import modele.plateau.*;

/** Cette classe a deux fonctions :
 *  (1) Vue : proposer une représentation graphique de l'application (cases graphiques, etc.)
 *  (2) Controleur : écouter les évènements clavier et déclencher le traitement adapté sur le modèle
 *
 */
public class VueControleur extends JFrame implements Observer {
    private Plateau plateau; // référence sur une classe de modèle : permet d'accéder aux données du modèle pour le rafraichissement, permet de communiquer les actions clavier (ou souris)
    private Jeu jeu;
    private final int sizeX; // taille de la grille affichée
    private final int sizeY;
    private static final int pxCase = 82; // nombre de pixel par case
    private static final int pxBouton = 64; // taille des icônes des boutons
    // icones affichées dans la grille
    // made public so that the machines have access to them
    public Image icoRouge;
    public Image[] icosBeltStraight;
    public Image[] icosBeltLeft;
    public Image[] icosBeltRight;
    public Image icoPoubelle;
    public Image icoMine;
    public Image icoGeneratrice;
    // public Image icoStack;
    public Image icoRotation;
    public Image icoCut;
    public Image icoInverter;
    public Image icoConcat;
    public Image icoMixer;
    public Image icoGoal;
    public Image icoUnderground;

    private Point mouse_hover = null;

    private JComponent grilleIP;

    private boolean mousePressed = false; // permet de mémoriser l'état de la souris, à vous de voir si cela peut vous être utile

    private ImagePanel[][] tabIP; // cases graphique (au moment du rafraichissement, chaque case va être associée à une icône background et front, suivant ce qui est présent dans le modèle)

    public VueControleur(Jeu _jeu) {
        jeu = _jeu;
        plateau = jeu.getPlateau();
        sizeX = plateau.SIZE_X;
        sizeY = plateau.SIZE_Y;

        chargerLesIcones();
        placerLesComposantsGraphiques();

        plateau.addObserver(this);

        mettreAJourAffichage();

    }

    private void chargerLesIcones() {

        icoRouge = new ImageIcon("./data/sprites/colors/blue.png").getImage();
        //icoBeltStraight = new ImageIcon("./data/sprites/buildings/belt_top.png").getImage();
        icosBeltStraight = new Image[14];
        for (int i=0; i<14 ; i++)
            icosBeltStraight[i] = new ImageIcon("./data/sprites/belt/built/forward_" + i + ".png").getImage();
        
        icosBeltLeft = new Image[14];
        for (int i=0; i<14 ; i++)
            icosBeltLeft[i] = new ImageIcon("./data/sprites/belt/built/left_" + i + ".png").getImage();

        icosBeltRight = new Image[14];
        for (int i=0; i<14 ; i++)
            icosBeltRight[i] = new ImageIcon("./data/sprites/belt/built/right_" + i + ".png").getImage();

        icoPoubelle = new ImageIcon("./data/sprites/buildings/trash.png").getImage();
        icoMine = new ImageIcon("./data/sprites/buildings/miner.png").getImage();
        icoGeneratrice = new ImageIcon("./data/sprites/buildings/item_producer.png").getImage();
        // icoStack = new ImageIcon("./data/sprites/buildings/stacker.png").getImage();
        icoRotation = new ImageIcon("./data/sprites/buildings/rotater-ccw.png").getImage();
        icoCut = new ImageIcon("./data/sprites/buildings/cutter.png").getImage();
        icoInverter = new ImageIcon("./data/sprites/buildings/inverter.png").getImage();
        icoConcat = new ImageIcon("./data/sprites/buildings/stacker.png").getImage();
        icoMixer = new ImageIcon("./data/sprites/buildings/mixer.png").getImage();
        icoGoal = new ImageIcon("./data/sprites/buildings/goal_acceptor.png").getImage();
        icoUnderground = new ImageIcon("./data/sprites/buildings/underground_belt.png").getImage();
    }

    private void setKeyBindings()
    {
        ActionMap actionMap = grilleIP.getActionMap();
        int condition = JComponent.WHEN_IN_FOCUSED_WINDOW;
        InputMap inputMap = grilleIP.getInputMap(condition);

        String key_rotate = "VK_R";
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_R, 0), key_rotate);

        actionMap.put(key_rotate, new AbstractAction(key_rotate) {
            @Override
            public void actionPerformed(ActionEvent actionEvt)
            {
                jeu.selected_machine.set_global_orient(jeu.selected_machine.dir.turnClockwise());
                
                System.out.println("New rotation: %s".formatted(jeu.selected_machine.dir.toString()));
            }
        });
    }

    private void placerLesComposantsGraphiques()
    {
        setTitle("ShapeCraft");
        setResizable(true);
        setSize(sizeX * pxCase + pxBouton + 16, sizeX * pxCase); // grille + panneau de boutons à droite
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // permet de terminer l'application à la fermeture de la fenêtre

        grilleIP = new JPanel(new GridLayout(sizeY, sizeX)); // grilleJLabels va contenir les cases graphiques et les positionner sous la forme d'une grille
        setKeyBindings();

        tabIP = new ImagePanel[sizeX][sizeY];

        for (int y = 0; y < sizeY; y++)
        {
            for (int x = 0; x < sizeX; x++)
            {
                ImagePanel iP = new ImagePanel();

                tabIP[x][y] = iP; // on conserve les cases graphiques dans tabJLabel pour avoir un accès pratique à celles-ci (voir mettreAJourAffichage() )

                final int xx = x; // permet de compiler la classe anonyme ci-dessous
                final int yy = y;
                // écouteur de clics
                iP.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        mousePressed = false;
                    }

                    @Override
                    public void mouseEntered(MouseEvent e) {
                        mouse_hover = new Point (xx, yy);
                        update(plateau, iP);
                        if (mousePressed)
                        {
                            // jeu.slide(xx, yy);
                        }
                    }

                    @Override
                    public void mousePressed(MouseEvent e) {
                        mousePressed = true;
                        if (e.getButton() == MouseEvent.BUTTON3)
                        {
                            jeu.getPlateau().removeMachine(new Point(xx, yy));
                            jeu.selected_machine = null;
                        }
                        else
                            jeu.press(xx, yy);
                    }

                    @Override
                    public void mouseReleased(MouseEvent e) {
                        mousePressed = false;

                    }
                });

                grilleIP.add(iP);
            }
        }
        add(grilleIP, BorderLayout.CENTER);

        // panneau de droite : un bouton par machine disponible
        JPanel panneauMachines = new JPanel(new GridLayout(3, 1));
        panneauMachines.add(creerBouton(icoGeneratrice, null, new MachineGeneratrice()));
        panneauMachines.add(creerBouton(icosBeltStraight[0], null, new MachineTapis()));
        panneauMachines.add(creerBouton(icosBeltRight[0], null, MachineTapis.new_turn_right()));
        panneauMachines.add(creerBouton(icosBeltLeft[0], null, MachineTapis.new_turn_left()));
        panneauMachines.add(creerBouton(icoPoubelle, null, new MachinePoubelle()));
        // panneauMachines.add(creerBouton(icoStack, null, new MachineStack()));
        panneauMachines.add(creerBouton(icoRotation, null, new MachineRotation()));
        panneauMachines.add(creerBouton(icoCut, null, new MachineCut()));
        panneauMachines.add(creerBouton(icoInverter, null, new MachineInversion()));
        panneauMachines.add(creerBouton(icoConcat, null, new MachineConcat()));
        panneauMachines.add(creerBouton(icoMixer, null, new MachineMixer()));
        panneauMachines.add(creerBouton(icoUnderground, null, new MachineUnderground()));

        JPanel panneauDroite = new JPanel(new BorderLayout());
        panneauDroite.add(panneauMachines, BorderLayout.NORTH);
        add(panneauDroite, BorderLayout.EAST);
    }

    /**
     * Crée un bouton (icône ou texte) qui transmet au modèle la classe de machine choisie
     */
    private JButton creerBouton(Image ico, String texte, final Machine classeMachine) {
        JButton bouton = new JButton(texte);
        if (ico != null) {
            bouton.setIcon(new ImageIcon(ico.getScaledInstance(pxBouton, pxBouton, Image.SCALE_SMOOTH)));
        }
        bouton.setPreferredSize(new Dimension(pxBouton + 16, pxBouton + 16));
        // écouteur de clics sur le bouton
        bouton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                jeu.choisirMachine(classeMachine);
            }
        });
        return bouton;
    }

    
    /**
     * Il y a une grille du côté du modèle ( jeu.getGrille() ) et une grille du côté de la vue (tabIP)
     */
    private void mettreAJourAffichage() {

        for (int x = 0; x < sizeX; x++) {
            for (int y = 0; y < sizeY; y++) {

                tabIP[x][y].setBackground((Image) null);

                tabIP[x][y].setFront(null);

                tabIP[x][y].setShape(null);

                tabIP[x][y].setTexte(null);

                Case c = plateau.caseALaPosition(new Point(x, y));

                Machine m = c.getMachine();

                if (m != null) {
                    m.draw(this, tabIP[x][y]);
                    tabIP[x][y].setSize(m.draw_size());
                    tabIP[x][y].setSubPos(m.draw_sub_pos());
                } else if (c.getGisement() != null) {
                    tabIP[x][y].setShape((Item)c.getGisement());
                }

                if (mouse_hover != null && jeu.selected_machine != null
                    && mouse_hover.x == x && mouse_hover.y == y)
                {
                    //tabIP[x][y].set transparency TODO
                    jeu.getSelectedMachine().draw(this, tabIP[x][y]);
                }
            }
        }
        grilleIP.repaint();
    }

    @Override
    public void update(Observable o, Object arg) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                mettreAJourAffichage();
            }
        }); 
    }
}
