package mancala;
import java.io.Serializable;

public class AyoRules extends GameRules implements Serializable{
    private static final long serialVersionUID = 1L;

    private final MancalaDataStructure board;

    public static final int P1_LOWER_BOUND = 1;
    public static final int P1_HIGHER_BOUND = 6;
    public static final int P2_LOWER_BOUND = 7;
    public static final int P2_HIGHER_BOUND = 12;

    public static final int PLAYER1 = 1;
    public static final int PLAYER2 = 2;

    public static final int ONE_STONE = 1;
    public static final int STONES_TO_CAPTURE = 13;

    public AyoRules() {
        super();
        board = getDataStructure();
   }

    @Override
    public int moveStones(final int startPit, final int playerNum) throws InvalidMoveException {
        final int lowerBound = (playerNum == PLAYER1) ? P1_LOWER_BOUND : P2_LOWER_BOUND;
        final int higherBound = (playerNum == PLAYER1) ? P1_HIGHER_BOUND : P2_HIGHER_BOUND;

        if (startPit < lowerBound || startPit > higherBound) {
            throw new InvalidMoveException("Invalid starting pit number.");
        }
        distributeStones(startPit);
        return board.getStoreCount(playerNum); 
    }

    @Override    
    /* default */ int distributeStones(final int startingPoint) {
        int currentStones;
        int totalStones = 0;
        board.setIterator(startingPoint, getPlayer(), true); 
        Countable currentSpot = board.current();
        do{
            currentStones = currentSpot.removeStones();
            totalStones += currentStones;
            for (int i = 0; i < currentStones; i++) {
                currentSpot = board.next();
                currentSpot.addStone();
            }
        } while(currentSpot.getStoneCount() > 1 && board.getStorePos() != 6 && board.getStorePos() != 13);

        final int currentPit = board.getIteratorPos();
        if((startingPoint <= 6 && currentPit < 6) ^ (startingPoint > 6 && currentPit >= 6)){ 
            currentStones = captureStones(currentPit);
            totalStones += board.addToStore(startingPoint <= 6 ? 1 : 2, currentStones);
        }
        switchPlayer();
        return totalStones;
    }

    private void switchPlayer(){                    
            if (getPlayer() == PLAYER1){
                setPlayer(PLAYER2);
            } else {
                setPlayer(PLAYER1);
            }        
    }

    @Override
    /* default */ int captureStones(final int stoppingPoint) {
        final int emptyStones = board.getNumStones(stoppingPoint);
        int stonesCaptured = 0;
        if (emptyStones == ONE_STONE) {
            stonesCaptured = board.removeStones(STONES_TO_CAPTURE-stoppingPoint);
        }
        return stonesCaptured;
    }
}