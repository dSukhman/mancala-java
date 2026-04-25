package mancala;

import java.util.ArrayList;
import java.io.Serializable;

/**
 * Abstract class representing the rules of a Mancala game.
 * KalahRules and AyoRules will subclass this class.
 */
public abstract class GameRules implements Serializable{
    private static final long serialVersionUID = 1L;

    private final MancalaDataStructure gameBoard;
    private int currentPlayer = 1; // Player number (1 or 2)
   
    private final ArrayList<Store> stores;

    /**
     * Constructor to initialize the game board.
     */
    public GameRules() {
        gameBoard = new MancalaDataStructure();
        stores = new ArrayList<>();
        setUpStores();
    }

    /**
     * Get the number of stones in a pit.
     *
     * @param pitNum The number of the pit.
     * @return The number of stones in the pit.
     */
    public int getNumStones(final int pitNum) {
        return gameBoard.getNumStones(pitNum);
    }
    
    /**
     * Get the game data structure.
     *
     * @return The MancalaDataStructure.
     */
    /* default */ MancalaDataStructure getDataStructure() {
        return gameBoard;
    }

    /**
     * Check if a side (player's pits) is empty.
     *
     * @param pitNum The number of a pit in the side.
     * @return True if the side is empty, false otherwise.
     */
    /* default */ boolean isSideEmpty(final int pitNum) throws PitNotFoundException{
        if (pitNum < 1 || pitNum > 12) {
            throw new PitNotFoundException("Invalid pit number.");
        }

        if (pitNum <= 6) {
            for (int i = 1; i < 7; i++) {
                if (gameBoard.getNumStones(i) > 0) {
                    return false; 
                }
            }
            return true; 
        } else {
            for (int i = 7; i < 13; i++) {
                if (gameBoard.getNumStones(i) > 0) {
                    return false; 
                }
            }
            return true; 
        }
    }    

    /**
     * Set the current player.
     *
     * @param playerNum The player number (1 or 2).
     */
    public void setPlayer(final int playerNum) {
        currentPlayer = playerNum;
    }

    public int getPlayer() {
        return currentPlayer;
    }
    /**
     * Perform a move and return the number of stones added to the player's store.
     *
     * @param startPit  The starting pit for the move.
     * @param playerNum The player making the move.
     * @return The number of stones added to the player's store.
     * @throws InvalidMoveException If the move is invalid.
     */
    public abstract int moveStones(int startPit, int playerNum) throws InvalidMoveException;

    /**
     * Distribute stones from a pit and return the number distributed.
     *
     * @param startPit The starting pit for distribution.
     * @return The number of stones distributed.
     */
    abstract int distributeStones(int startPit);

    /**
     * Capture stones from the opponent's pit and return the number captured.
     *
     * @param stoppingPoint The stopping point for capturing stones.
     * @return The number of stones captured.
     */
    abstract int captureStones(int stoppingPoint);

    /**
     * Register two players and set their stores on the board.
     *
     * @param one The first player.
     * @param two The second player.
     */
    public void registerPlayers(final Player one, final Player two) {
        setUpStores();
        stores.get(0).setOwner(one);
        stores.get(1).setOwner(two);
        one.setStore(stores.get(0));
        two.setStore(stores.get(1));

        gameBoard.setStore(stores.get(0),1);
        gameBoard.setStore(stores.get(1),2);
            // this method can be implemented in the abstract class.


        /* make a new store in this method, set the owner
         then use the setStore(store,playerNum) method of the data structure*/
    }
    public final void setUpStores() {
        stores.clear();
        stores.add(new Store());
        stores.add(new Store());

    }
    /**
     * Reset the game board by setting up pits and emptying stores.
     */
    public void resetBoard() {
        gameBoard.setUpPits();
        setUpStores();
        gameBoard.emptyStores();
    }

    @Override
    public String toString() {
        final StringBuilder mancalaBoard = new StringBuilder(); 
        mancalaBoard.append("-----------------Mancala Board Representation-----------------").append("\n");

        mancalaBoard.append(stores.get(0).getOwner().toString());
        mancalaBoard.append("\nPlayer One Pits: \n");
        for (int i = 1; i < 7; i++){
            mancalaBoard.append("Pit " + i +": ").append(getNumStones(i)).append(" | "); 
        }
        mancalaBoard.append("\nPlayer One Store: ").append(stores.get(0).toString()).append("\n");
        
        for (int i = 0; i < 100; i++){
            mancalaBoard.append("-");
        }

        mancalaBoard.append("\n").append(stores.get(1).getOwner().toString());
        mancalaBoard.append("\nPlayer Two Pits: \n");
        for (int i = 7; i < 13; i++){
            mancalaBoard.append("Pit " + i +": ").append(getNumStones(i)).append(" | "); 
        }
        mancalaBoard.append("\nPlayer Two Store: ").append(stores.get(1).toString()).append("\n");

        for (int i = 0; i < 100; i++){
            mancalaBoard.append("-");
        }
        mancalaBoard.append("\n");
        return mancalaBoard.toString();
    }
}

