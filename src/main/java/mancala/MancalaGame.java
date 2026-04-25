package mancala;
import java.io.Serializable;
import java.util.ArrayList;

public class MancalaGame implements Serializable{
    private static final long serialVersionUID = 1L;

    private final ArrayList<Player> players;
    private Player currentPlayer;
    private GameRules board;

    public MancalaGame() {
        players = new ArrayList<>();
        board = new KalahRules();
    }

    public GameRules getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public int getNumStones(final int pitNum) throws PitNotFoundException {
        return board.getNumStones(pitNum);
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public int getStoreCount(final Player player) throws NoSuchPlayerException {
        if (!players.contains(player)){
            throw new NoSuchPlayerException("Player not found.");
        }
        return player.getStoreCount();
    }

    public Player getWinner() throws GameNotOverException {
        if(!isGameOver()){
            throw new GameNotOverException("Game is not over!");
        }

        for (int i = 1; i < 7; i++){
            players.get(0).getStore().addStones(board.getNumStones(i));
        }
        for (int i = 7; i < 13; i++){
            players.get(1).getStore().addStones(board.getNumStones(i));
        }

        final int playerOne = players.get(0).getStoreCount();
        final int playerTwo = players.get(1).getStoreCount();
        Player winner;

        if (playerOne == playerTwo){
            winner = null;
        } else if (playerOne > playerTwo){
            winner = players.get(0);
        } else { 
            winner = players.get(1);
        }
        return winner;
    }

    public boolean isGameOver() {
        boolean isGameover = false;
        try {
            if(board.isSideEmpty(1) || board.isSideEmpty(7)){
                isGameover = true;
            }
        } catch (PitNotFoundException e) {
            System.out.println("Invalid pit: " + e.getMessage());
        }
        return isGameover;
    }

    public int move(final int startPit) throws InvalidMoveException {    
        try {
            final int currentPlay = players.get(0).equals(currentPlayer) ? 1 : 2;
            board.moveStones(startPit, currentPlay);        
            setCurrentPlayer(players.get(board.getPlayer()-1));
            return stonesRemaining(startPit);
        } catch (PitNotFoundException e){
            System.out.println("Invalid input. Please enter a number in the range.");
        } catch (InvalidMoveException e) {
            System.out.println("Invalid move: " + e.getMessage());
        }
        return 0;
    }

    public int stonesRemaining(final int startPit) throws PitNotFoundException{
        if (startPit < 1 || startPit > 12) {
            throw new PitNotFoundException("Invalid pit number.");
        }       
        int stonesLeft = 0;
        if (startPit <= 6) {
            for (int i = 1; i < 7; i++) {
                stonesLeft += board.getNumStones(i);
            }
        } else {
            for (int i = 7; i < 13; i++) {
                stonesLeft += board.getNumStones(i);
            }
        }
        return stonesLeft; 
    }

    public void setBoard(final GameRules theBoard) {
        board = theBoard;
    }

    public void setCurrentPlayer(final Player player) {
        currentPlayer = player;
    }

    public void setPlayers(final Player onePlayer, final Player twoPlayer) {
        players.add(onePlayer);
        players.add(twoPlayer);
        setCurrentPlayer(onePlayer);
        board.registerPlayers(onePlayer, twoPlayer);
    }

    public void startNewGame() {
        board.resetBoard();
    }

    public void newKalahGame(){
        board = new KalahRules();
        startNewGame();
    }

    public void newAyoGame(){
        board = new AyoRules();
        startNewGame();
    }

    @Override
    public String toString() {
        return board.toString();
    }
}

