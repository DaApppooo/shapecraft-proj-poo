package modele.plateau;

public enum Direction {
    North(0, -1), South(0, 1), East(1, 0), West(-1, 0);

    final int dx;
    final int dy;
    private Direction(int _dx, int _dy) {
        dx = _dx;
        dy = _dy;
    }

    public Direction turnClockwise()
    {
        return Direction.fromIndex((this.asIndex() + 1) % len());
    }
    public Direction turnAnticlockwise()
    {
        return Direction.fromIndex((this.asIndex() + 3) % len());
    }
    public Direction flip()
    {
        return switch (this)
        {
            case North -> South;
            case South -> North;
            case East ->  West;
            case West ->  East;
            default -> throw new RuntimeException("Invalid state for Direction.");
        };
    }

    static public int len() { return 4; }
    static Direction fromIndex(int index)
    {
        return switch (index)
        {
            case 0 -> North;
            case 1 -> East;
            case 2 -> South;
            case 3 -> West;
            default -> throw new RuntimeException("Invalid index. No direction associated.");
        };
    }
    public int asIndex()
    {
        if (this == North)
            return 0;
        else if (this == East)
            return 1;
        else if (this == South)
            return 2;
        else if (this == West)
            return 3;
        else
            throw new RuntimeException("Invalid direction. No index associated.");
    }
    public double getAngle()
    {
        return switch (this)
        {
            case North -> 0;
            case East -> Math.PI/2;
            case South -> Math.PI;
            case West -> Math.PI/2*3;
        };
    }
}
