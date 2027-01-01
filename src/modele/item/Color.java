package modele.item;


public enum Color {
    Red(java.awt.Color.RED),
    Green(java.awt.Color.GREEN),
    Blue(java.awt.Color.BLUE),
    Yellow(java.awt.Color.YELLOW),
    Purple(new java.awt.Color(100, 50, 255)),
    Cyan(java.awt.Color.CYAN),
    White(java.awt.Color.WHITE),
    Black(java.awt.Color.BLACK);

    public final java.awt.Color color;
    Color(java.awt.Color c)
    {
        this.color = c;
    }

    public Color mix(Color other)
    {
        if (other == null)
            return this;
        return switch (this)
        {
            case White -> other;
            case Yellow, Purple, Cyan -> switch (other)
            {
                case White -> this;
                default -> Black;
            };
            case Red -> switch (other)
            {
                case White, Red -> Red;
                case Green -> Yellow;
                case Blue -> Purple;
                default -> Black;
            };
            case Blue -> switch (other)
            {
                case White, Blue -> Blue;
                case Green -> Cyan;
                case Red -> Purple;
                default -> Black;
            };

            case Green -> switch (other)
            {
                case White, Green -> Green;
                case Blue -> Cyan;
                case Red -> Yellow;
                default -> Black;
            };
            case Black -> Black;
        };
    }

    public String toString()
    {
        return this.color.toString();
    }
}
