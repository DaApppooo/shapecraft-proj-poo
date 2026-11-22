package modele.item;

import java.awt.*;

public enum SubShape {
    Circle, Carre, Fan, Star, None;

    public void draw(Graphics2D g, Rectangle rect)
    {
        switch (this)
        {
            case Carre -> g.fillRect(rect.x, rect.y, rect.width, rect.height);
            case Circle -> g.fillOval(
                    rect.x + rect.width/2,
                    rect.y + rect.height/2,
                    rect.width/2,
                    rect.height/2
            );
            default -> throw new RuntimeException("TODO");
        }
    }
}
