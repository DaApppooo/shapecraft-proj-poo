package modele.plateau;

public class Point {
    public  int x;
    public  int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Point offset(Direction dir)
    {
        return new Point(x + dir.dx, y + dir.dy);
    }

}
