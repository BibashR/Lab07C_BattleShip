public class BattleshipGame {
    private final BattleshipBoard board;
    private int missCounter;
    private int strikeCounter;
    private int totalMiss;
    private int totalHit;

    public BattleshipGame() {
        board = new BattleshipBoard();
        reset();
    }

    public void reset() {
        board.placeShipsRandomly();
        missCounter = 0;
        strikeCounter = 0;
        totalMiss = 0;
        totalHit = 0;
    }

    public BattleshipBoard getBoard() {
        return board;
    }

    public int getMissCounter() { return missCounter; }
    public int getStrikeCounter() { return strikeCounter; }
    public int getTotalMiss() { return totalMiss; }
    public int getTotalHit() { return totalHit; }

    public enum MoveOutcome { ALREADY, MISS, HIT, SUNK, WIN, LOSE }

    public MoveOutcome processMove(int r, int c) {
        BattleshipBoard.FireResult res = board.fire(r, c);
        switch (res) {
            case ALREADY: return MoveOutcome.ALREADY;
            case MISS:
                missCounter++;
                totalMiss++;
                if (missCounter >= 5) {
                    strikeCounter++;
                    missCounter = 0;
                    if (strikeCounter >= 3) return MoveOutcome.LOSE;
                }
                return MoveOutcome.MISS;
            case HIT:
                totalHit++;
                missCounter = 0;
                return MoveOutcome.HIT;
            case SUNK:
                totalHit++;
                missCounter = 0;
                if (board.allShipsSunk()) return MoveOutcome.WIN;
                return MoveOutcome.SUNK;
            default:
                return MoveOutcome.MISS;
        }
    }
}
