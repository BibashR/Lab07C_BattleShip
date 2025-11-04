public class Cell {
    private boolean hasShip;
    private boolean hit;
    private Ship ship;

    public Cell() {
        hasShip = false;
        hit = false;
        ship = null;
    }

    public boolean hasShip() {
        return hasShip;
    }

    public void placeShip(Ship s) {
        hasShip = true;
        ship = s;
    }

    public boolean isHit() {
        return hit;
    }

    public Ship getShip() {
        return ship;
    }

    public void markHit() {
        hit = true;
        if (ship != null) ship.registerHit();
    }

    public void markMiss() {
        hit = true;
    }

    public String toString() {
        if (!hit) return "~";
        if (hasShip) return "X";
        return "M";
    }
}
