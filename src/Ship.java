import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final int length;
    private final List<Point> coords = new ArrayList<>();
    private int hitCount = 0;

    public Ship(int length) {
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public void addCoordinate(int r, int c) {
        coords.add(new Point(r, c));
    }

    public List<Point> getCoordinates() {
        return coords;
    }

    public void registerHit() {
        hitCount++;
    }

    public boolean isSunk() {
        return hitCount >= length;
    }
}
