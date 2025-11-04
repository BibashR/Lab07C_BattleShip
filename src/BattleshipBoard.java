import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BattleshipBoard {
    public static final int SIZE = 10;
    private final Cell[][] grid = new Cell[SIZE][SIZE];
    private final List<Ship> ships = new ArrayList<>();
    private final Random rand = new Random();

    public BattleshipBoard() {
        for (int r = 0; r < SIZE; r++) for (int c = 0; c < SIZE; c++) grid[r][c] = new Cell();
    }

    public void clear() {
        ships.clear();
        for (int r = 0; r < SIZE; r++) for (int c = 0; c < SIZE; c++) {
            grid[r][c] = new Cell();
        }
    }

    public List<Ship> getShips() {
        return ships;
    }

    public Cell getCell(int r, int c) {
        return grid[r][c];
    }

    public enum FireResult { ALREADY, MISS, HIT, SUNK }

    public FireResult fire(int r, int c) {
        Cell cell = grid[r][c];
        if (cell.isHit()) return FireResult.ALREADY;
        if (cell.hasShip()) {
            cell.markHit();
            Ship s = cell.getShip();
            if (s.isSunk()) return FireResult.SUNK;
            return FireResult.HIT;
        } else {
            cell.markMiss();
            return FireResult.MISS;
        }
    }

    public void placeShipsRandomly() {
        clear();
        int[] sizes = {5,4,3,3,2};
        for (int size : sizes) {
            placeShipRandom(size);
        }
    }

    private void placeShipRandom(int length) {
        boolean placed = false;
        int attempts = 0;
        while (!placed && attempts < 1000) {
            attempts++;
            boolean vertical = rand.nextBoolean();
            int row = rand.nextInt(SIZE);
            int col = rand.nextInt(SIZE);
            if (canPlace(row, col, length, vertical)) {
                Ship s = new Ship(length);
                for (int i = 0; i < length; i++) {
                    int r = vertical ? row + i : row;
                    int c = vertical ? col : col + i;
                    grid[r][c].placeShip(s);
                    s.addCoordinate(r, c);
                }
                ships.add(s);
                placed = true;
            }
        }
        if (!placed) throw new RuntimeException("Failed to place ship of length " + length);
    }

    private boolean canPlace(int row, int col, int length, boolean vertical) {
        if (vertical) {
            if (row + length > SIZE) return false;
            for (int i = 0; i < length; i++) {
                if (grid[row + i][col].hasShip()) return false;
            }
        } else {
            if (col + length > SIZE) return false;
            for (int i = 0; i < length; i++) {
                if (grid[row][col + i].hasShip()) return false;
            }
        }
        return true;
    }

    public int getTotalShipCells() {
        int sum = 0;
        for (Ship s : ships) sum += s.getLength();
        return sum;
    }

    public boolean allShipsSunk() {
        for (Ship s : ships) if (!s.isSunk()) return false;
        return true;
    }
}
