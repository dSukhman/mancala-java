package mancala;
import java.io.Serializable;

public class KalahRules extends GameRules implements Serializable{
    private static final long serialVersionUID = 1L;

    private final MancalaDataStructure board;

    public static final int P1_LOWER_BOUND = 1;
    public static final int P1_HIGHER_BOUND = 6;
    public static final int P2_LOWER_BOUND = 7;
    public static final int P2_HIGHER_BOUND = 12;

    public static final int PLAYER1 = 1;
    public static final int PLAYER2 = 2;

    public static final int ZERO_STONE = 0;
    public static final int ONE_STONE = 1;
    public static final int STONES_TO_CAPTURE = 13;

    public KalahRules() {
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
        final int initialStones = getNumStones(startPit);
        distributeStones(startPit);
        switchPlayer(initialStones+startPit);
        return board.getStoreCount(playerNum);
    }

    @Override    
    /* default */ int distributeStones(final int startingPoint) {
        int numStones = board.removeStones(startingPoint);
        board.setIterator(startingPoint, getPlayer(), false);
        Countable currentSpot = board.current();
        for (int i = 0; i < numStones-1; i++) {
            currentSpot = board.next();
            currentSpot.addStone();
        }        

        currentSpot = board.next();
        final int currentPit = board.getIteratorPos();
        final int emptyStones = board.getNumStones(currentPit);
        if((startingPoint <= 6 && currentPit <= 6) ^ (startingPoint > 6 && currentPit > 6) && emptyStones == 0){ 
            int capturedStones = captureStones(currentPit);
            numStones += board.addToStore(startingPoint <= 6 ? PLAYER1 : PLAYER2, capturedStones);
        } else{
            currentSpot.addStone();
        }
        return numStones;
    }  

    private void switchPlayer(final int storeIndex){        
            if (storeIndex == P2_LOWER_BOUND || storeIndex == STONES_TO_CAPTURE){
                setPlayer(storeIndex == P2_LOWER_BOUND ? PLAYER1 : PLAYER2);            
            } else if (getPlayer() == PLAYER1){
                setPlayer(PLAYER2);
            } else {
                setPlayer(PLAYER1);
            }        
    }

    @Override
    /* default */ int captureStones(final int stoppingPoint) {
        final int emptyStones = board.removeStones(stoppingPoint);
        int stonesCaptured = ZERO_STONE;
        if (emptyStones == ZERO_STONE || emptyStones == ONE_STONE) {
            stonesCaptured = board.removeStones(STONES_TO_CAPTURE-stoppingPoint);
        }
        return stonesCaptured + ONE_STONE;
    }
}