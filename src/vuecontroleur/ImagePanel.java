package vuecontroleur;

import modele.item.ItemShape;
import modele.item.SubShape;

import javax.swing.*;
import java.awt.*;

public class ImagePanel extends JPanel
{
    private Image imgBackground;
    private Image imgFront;
    private String texte;
    private ItemShape shape;
    private double angle;
    private float xoffset;
    private float yoffset;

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

    public void setShape(ItemShape _shape)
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

        final int bordure = 1;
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
        g.drawRoundRect(bordure, bordure, widthBack, heigthBack, bordure, bordure);

        g.rotate(angle, getWidth()/2.0, getHeight()/2.0);
        if (imgBackground != null)
        {
            g.drawImage(imgBackground, xBack, yBack, widthBack, heigthBack, this);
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
            g.drawString(texte, texteX, texteY);
        }

        if (shape != null)
        {
            // TODO autres layers
            SubShape[] tabS = shape.getSubShapes(ItemShape.Layer.one);
            modele.item.Color[] tabC = shape.getColors(ItemShape.Layer.one);

            for (int i = 0; i < 4; i++)
            {
                // C'est quant même bcp plus clean comme ça nn ?
                SubShape ss = tabS[i];

                if (ss != SubShape.None)
                {

                    g.setColor(tabC[i].color);

                    ss.draw(g, new Rectangle(
                            xFront + (widthFront / 2) * ((i >> 1) ^ 1),
                            yFront + (heigthFront / 2) * ((i & 1) ^ ((i >> 1) & 1)),
                            widthFront / 2,
                            heigthFront / 2
                    ));
                }
            }
        }
        //end paintComponent
    }
}




