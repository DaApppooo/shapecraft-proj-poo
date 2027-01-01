package vuecontroleur;

import modele.item.Item;
import modele.item.Shape;

import javax.swing.*;
import java.awt.*;

public class ImagePanel extends JPanel
{
    private Image imgBackground;
    private Image imgFront;
    private String texte;
    private Item shape;
    private double angle;
    private float xoffset;
    private float yoffset;
    // Total size (texture should be stretched along what amount of grid cells)
    private modele.plateau.Point size;
    // Relative position within the texture (how many cells away we are from the sub_pos=(0,0) JPanel)
    private modele.plateau.Point sub_pos;

    ImagePanel()
    {
        super();
        size = new modele.plateau.Point(1, 1);
        sub_pos = new modele.plateau.Point(0, 0);
    }

    public void setSize(modele.plateau.Point size)
    {
        this.size = size;
    }
    public void setSubPos(modele.plateau.Point sub_pos)
    {
        this.sub_pos = sub_pos;
    }

    public void setBackground(Image _imgBackground)
    {
        imgBackground = _imgBackground;
    }

    // x and y are ratios over this panel
    public void setOffset(float x, float y)
    {
        xoffset = x;
        yoffset = y;
    }

    public void setFront(Image _imgFront)
    {
        imgFront = _imgFront;
    }

    public void setTexte(String _texte)
    {
        texte = _texte;
    }

    public void setShape(Item _shape)
    {
        shape = _shape;
    }

    public void setRotation(double angle)
    {
        this.angle = angle;
    }

    @Override
    protected void paintComponent(Graphics g_)
    {
        var g = (Graphics2D) g_;
        super.paintComponent(g);

        final int bordure = 0;
        final int xBack = bordure;
        final int yBack = bordure;
        final int widthBack = getWidth() - bordure * 2;
        final int heigthBack = getHeight() - bordure * 2;

        final int subPartWidth = widthBack / 4;
        final int subPartHeigth = heigthBack / 4;

        final int xFront = bordure + subPartWidth;
        final int yFront = bordure + subPartHeigth;
        final int widthFront = subPartWidth * 2;
        final int heigthFront = subPartHeigth * 2;

        // cadre
        var prev = g.getColor();
        g.setColor(Color.GRAY);
        g.drawRoundRect(bordure, bordure, widthBack, heigthBack, bordure, bordure);
        g.setColor(prev);

        g.rotate(angle, getWidth()/2.0, getHeight()/2.0);
        if (imgBackground != null)
        {
            final int sprite_unit = 192;
            g.drawImage(
                imgBackground,
                // DST:
                xBack, yBack,
                (xBack + widthBack),
                (yBack + heigthBack),
                // SRC:
                sprite_unit * sub_pos.x,
                sprite_unit * sub_pos.y,
                sprite_unit * (sub_pos.x+1),
                sprite_unit * (sub_pos.y+1),
                this
            );
        }

        g.translate(xoffset * getWidth(), yoffset * getHeight());

        if (imgFront != null)
        {
            g.drawImage(imgFront, xFront, yFront, widthFront, heigthFront, this);
        }
        g.rotate(-angle, getWidth()/2.0, getHeight()/2.0);

        if (texte != null)
        {
            Font font = g.getFont().deriveFont(Font.BOLD, 20f);
            g.setFont(font);
            g.setColor(Color.BLACK);
            FontMetrics fm = g.getFontMetrics(font);
            int texteX = (getWidth() - fm.stringWidth(texte)) / 2;
            int texteY = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
            if (shape != null)
            {
                texteY -= 20;
            }
            g.drawString(texte, texteX, texteY);
        }

        if (shape != null)
        {
            for (int j = 0; j < shape.layer_count(); j++)
            {
                Shape[] tabS = shape.getSubShapes(j);
                modele.item.Color[] tabC = shape.getColors(j);

                for (int i = 0; i < 4; i++)
                {
                    // C'est quant même bcp plus clean comme ça nn ?
                    Shape ss = tabS[i];

                    if (ss != Shape.None)
                    {
                        g.setColor(tabC[i].color);

                        int shapeY = yFront + (heigthFront / 2) * ((i >> 1) & 1) + j;
                        if (texte != null)
                        {
                            shapeY += 5;
                        }

                        ss.draw(g, new Rectangle(
                                xFront + (widthFront / 2) * ((i & 1) ^ ((i >> 1) & 1)) + j,
                                shapeY,
                                widthFront / 2,
                                heigthFront / 2
                        ));
                    }
                }
            }
        }
    }
}




