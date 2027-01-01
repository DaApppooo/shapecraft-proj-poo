package modele.item;

public class SubShape
{
    public Color color;
    public Shape shape;

    public SubShape()
    {
        this.color = null;
        this.shape = Shape.None;
    }

    public SubShape(Color color, Shape shape)
    {
        this.color = color;
        this.shape = shape;
    }

    public SubShape clone()
    {
        return new SubShape(color, shape);
    }

    public String toString()
    {
        return "SubShape(shape=%s, color=%s)".formatted(
            shape.toString(),
            color == null ? "null" : color.toString()
        );
    }
}
