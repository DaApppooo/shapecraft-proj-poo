package modele.plateau;

public class Point {
    public  int x;
    public  int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point p) {
        this.x = p.x;
        this.y = p.y;
    }

    public Point offset(Direction dir)
    {
        return new Point(x + dir.dx, y + dir.dy);
    }

    public Point offset(Point d)
    {
        return new Point(x + d.x, y + d.y);
    }
    public Point offset(int xx, int yy)
    {
        return new Point(x + xx, y + yy);
    }
}
