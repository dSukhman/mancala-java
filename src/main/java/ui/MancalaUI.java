package ui;

import javax.swing.JTextField;
import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.BoxLayout;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JFileChooser;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

import java.io.IOException;
import mancala.Saver;
import java.io.File;

import mancala.MancalaGame;
import mancala.Player;
import mancala.UserProfile;

import mancala.InvalidMoveException;
import mancala.PitNotFoundException;
import mancala.GameNotOverException;
import mancala.NoSuchPlayerException;

public class MancalaUI extends JFrame {
    private JPanel infoPanel;
    private JPanel boardGrid;
    private JPanel quitButton;

    private JMenuBar menuBar;
    private PositionAwareButton[][] buttons;
    private MancalaGame game;
    private JFrame frame;

    private JLabel currentPlayerLabel;

    private JTextField playerOneTextField;
    private JTextField playerTwoTextField;
    private Player playerOne;
    private Player playerTwo;

    private JLabel playerOneInfo;
    private JLabel playerTwoInfo;

    private JLabel playerOneStore;
    private JLabel playerTwoStore;

    private int currentPit;
    private int currentGame = 1; //1 for kalah, 2 for ayo

    public MancalaUI(String title) {
        super();
        game = new MancalaGame();
        setupPlayers();

        basicSetUp(title);
        setupInfoPanel();
        setupBoardGrid();
        setupQuitButton();
        add(infoPanel, BorderLayout.NORTH);
        add(boardGrid, BorderLayout.CENTER);
        add(makeButtonPanelEast(),BorderLayout.EAST); 
        add(makeButtonPanelWest(),BorderLayout.WEST); 
        add(quitButton, BorderLayout.SOUTH);
        frame = this;
        updateGUI();
        makeMenu();
        setJMenuBar(menuBar);
        pack();
    }

    private void basicSetUp(String title){
        this.setTitle(title);
        infoPanel = new JPanel();
        boardGrid = new JPanel();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
    }

     public static void main(String[] args) {
        MancalaUI mancalaUI = new MancalaUI("Mancala: Ayo / Kalah");
        mancalaUI.setVisible(true);
    }

    private void setupPlayers(){
        playerOne = new Player("Player 1");
        playerTwo = new Player("Player 2");
        game.setPlayers(playerOne, playerTwo);
        playerOneInfo = new JLabel();
        playerTwoInfo = new JLabel();
        updatePlayerOneInfo();
        updatePlayerTwoInfo();

        playerOneStore = new JLabel();
        playerTwoStore = new JLabel();
        updatePlayerOneStore();
        updatePlayerTwoStore();
    }

    private JPanel startupMessage() {
        JPanel temp = new JPanel();
        temp.add(new JLabel("Welcome to Mancala, choose your move!"));
        return temp;
    }

    private void updateCurrentPlayerLabel() {
        currentPlayerLabel.setText("Current Player: " + game.getCurrentPlayer().getName());
    }

    public void setupInfoPanel(){
        currentPlayerLabel = new JLabel();
        updateCurrentPlayerLabel();
        infoPanel.add(startupMessage());
        infoPanel.add(currentPlayerLabel);
    }  

    public void setupBoardGrid(){
        boardGrid.add(playerTwoStore);
        boardGrid.add(makeMancalaGrid(2,6));
        boardGrid.add(playerOneStore);
    }  

    public void setupQuitButton(){
        quitButton = new JPanel();
        quitButton.add(makeQuitButton());
    }

    private JButton makeQuitButton() {
        JButton quitJButton = new JButton("Quit Game");
        quitJButton.addActionListener(e -> {
            confirmQuit();
        });
        return quitJButton;
    }

    private JPanel makeButtonPanelEast() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(makeKalahGameButton());
        buttonPanel.add(makeKalahButton());
        buttonPanel.add(makeAyoGameButton());
        buttonPanel.add(makeAyoButton());
        return buttonPanel;
    }

    private JButton makeKalahGameButton() {
        JButton button = new JButton("New Kalah Game");
        button.addActionListener(e -> {
                game.newKalahGame();
                newGame();
                currentGame = 1;
        });
        return button;
    }
    
    private JButton makeKalahButton() {
        JButton button = new JButton("Kalah Info");
        button.addActionListener(e -> kalah());
        return button;
    }

    private void kalah() {
        String message = "<html>In the game of Kalah, players take turns picking up all the pieces from"
                        + "any hole on their side, placing one stone in each subsequent hole, and depositing"
                        + "one in their store if they reach it. <br> Players earn a free turn if the last"
                        + "piece goes into their store. Additionally, players capture pieces from the opposite hole" 
                        + "if the last piece lands in an empty hole on their side. <br> The objective is to" 
                        + "strategically play, aiming to empty one side of the board to achieve victory.</html>";
        JOptionPane.showMessageDialog(null, message);
    }

    private JButton makeAyoGameButton() {
        JButton button = new JButton("New Ayo Game");
        button.addActionListener(e -> {
            game.newAyoGame();
            newGame();
            currentGame = 2;
        });
        return button;
    }

    private JButton makeAyoButton() {
        JButton button = new JButton("Ayoayo Info");
        button.addActionListener(e -> ayo());
        return button;
    }

    private void ayo() {
        String message = "<html>In the game of Ayoayo, a simplified version of Mancala, players follow rules" 
                        + "akin to Kalah for starting and ending the game. <br> Variations include excluding"
                        + "the starting pit when sowing seeds, redistributing stones if the last one lands in"
                        + "a pit with stones, and capturing the opponent's stones when the last one lands in"
                        + "an empty pit opposite a pit with stones.</html>";
        JOptionPane.showMessageDialog(null, message);
    }

    private void confirmQuit() {
        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to quit the game?",
                "Confirm Quit",
                JOptionPane.YES_NO_OPTION);

        if (result == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private JPanel makeButtonPanelWest(){
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(playerOneInfo);
        buttonPanel.add(changeName(playerOne));
        buttonPanel.add(saveProfileButton(playerOne));
        buttonPanel.add(loadProfileButton(playerOne));
        buttonPanel.add(playerTwoInfo);
        buttonPanel.add(changeName(playerTwo));
        buttonPanel.add(saveProfileButton(playerTwo));
        buttonPanel.add(loadProfileButton(playerTwo));
        return buttonPanel;       
    }

    private void updatePlayerOneInfo() {
        playerOneInfo.setText(playerInfo(playerOne));
    }
    
    private void updatePlayerTwoInfo() {
        playerTwoInfo.setText(playerInfo(playerTwo));
    }

    private String playerInfo(Player player) {
        UserProfile userProfile = player.getUserProfile();
        String info = "<html>User Name: " + userProfile.getUserName() + "<br>" 
                    + "Kalah Games: " + userProfile.getNumKalahGames() + "<br>" 
                    + "Ayo Games: " + userProfile.getNumAyoGames() + "<br>" 
                    + "Kalah Wins: " + userProfile.getNumKalahWins() + "<br>" 
                    + "Ayo Wins: " + userProfile.getNumAyoWins() + "</html>";
        return info;
    }

    private JButton changeName(Player player) {
        JButton button = new JButton("Change Player Name");
        button.addActionListener(e -> enterName(e, player));
        return button;
    }

    private void enterName(ActionEvent e, Player player) {
        String name = JOptionPane.showInputDialog("Please enter a name: ");
        player.setName(name);
        updatePlayerOneInfo();
        updatePlayerTwoInfo();
    }

    private JButton saveProfileButton(Player player) {
        JButton button = new JButton("Save Player Profile");
        button.addActionListener(e -> savePlayerProfile(e, player));
        return button;
    }

    private JButton loadProfileButton(Player player) {
        JButton button = new JButton("Load Player Profile");
        button.addActionListener(e -> loadPlayerProfile(e, player));
        return button;
    }

    private void savePlayerProfile(ActionEvent e, Player player) {
        String filename = JOptionPane.showInputDialog("Please enter a file name: ");
        File assetsDir = new File("assets");
        if (!assetsDir.exists()) {
            assetsDir.mkdirs(); 
        }
        try {
            Saver.saveObject(player.getUserProfile(), filename);
            JOptionPane.showMessageDialog(frame, "Player profile saved successfully!");
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error saving player profile.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void loadPlayerProfile(ActionEvent e, Player player) {
        JFileChooser fileChooser = new JFileChooser(new File("//assets"));
        int userChoice = fileChooser.showOpenDialog(frame);

        if (userChoice == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                UserProfile loadedProfile = (UserProfile) Saver.loadObject(file.getName());
                player.setUserProfile(loadedProfile);
                player.setName(player.getUserProfile().getUserName());
                updatePlayerOneInfo();
                updatePlayerTwoInfo();
                updateCurrentPlayerLabel();
                JOptionPane.showMessageDialog(frame, "Player profile loaded successfully!");
            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error loading"
                + "player profile.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JPanel makeMancalaGrid(int wide, int tall) {
        JPanel panel = new JPanel();
        buttons = new PositionAwareButton[tall][wide];
        panel.setLayout(new GridLayout(wide, tall));
        for (int y = 0; y < tall; y++) {
            for (int x = 0; x < wide; x++) {
                buttons[y][x] = new PositionAwareButton();
                buttons[y][x].setAcross(x + 1);
                buttons[y][x].setDown(y + 1);
                buttons[y][x].addActionListener(e -> {
                    PositionAwareButton clickedButton = (PositionAwareButton) e.getSource();
                    int across = clickedButton.getAcross();
                    int down = clickedButton.getDown();
                    currentPit = currentPit(across, down);

                    handleMove();  
                    updateGUI();
                });
                panel.add(buttons[y][x]);
            }
        }
        return panel;
    }

    private void updateGUI() {
        int counter = 12;
        updatePlayerOneStore();
        updatePlayerTwoStore();
        for (int y = 0; y < buttons.length; y++) {
            for (int x = 0; x < buttons[y].length; x++) {
                try {
                    buttons[y][x].setText(String.valueOf(game.getNumStones(counter)));
                    if (counter > 7){
                        counter--;
                    } else if (counter == 7){
                        counter = 1;
                    } else{
                        counter++;
                    }
                } catch (PitNotFoundException e) {
                    System.out.println("Invalid move: " + e.getMessage());
                }
            }
        }
    }

    private int currentPit(int y, int x){
        int currentPitPos = 0;
        if(x == 1 && y == 1){
            currentPitPos = 12;
        } else if(x==1 && y == 2){
            currentPitPos = 11;
        } else if(x==2 && y == 1){
            currentPitPos = 10;
        } else if(x==2 && y == 2){
            currentPitPos = 9;
        } else if(x==3 && y == 1){
            currentPitPos = 8;
        } else if(x==3 && y == 2){
            currentPitPos = 7;
        } else if(x==6 && y == 2){
            currentPitPos = 6;
        } else if(x==6 && y == 1){
            currentPitPos = 5;
        } else if(x==5 && y == 2){
            currentPitPos = 4;
        } else if(x==5 && y == 1){
            currentPitPos = 3;
        } else if(x==4 && y == 2){
            currentPitPos = 2;
        } else if(x==4 && y == 1){
            currentPitPos = 1;
        }
        return currentPitPos;
    }

    private void updatePlayerOneStore(){
        try{
            playerOneStore.setText(String.valueOf(game.getStoreCount(playerOne)));
        } catch (NoSuchPlayerException e) {
            e.printStackTrace(); 
            JOptionPane.showMessageDialog(this, "Error finding the player.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updatePlayerTwoStore(){
        try{
            playerTwoStore.setText(String.valueOf(game.getStoreCount(playerTwo)));
        } catch (NoSuchPlayerException e) {
            e.printStackTrace(); 
            JOptionPane.showMessageDialog(this, "Error finding the player.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleMove() {
        try {
            if(game.getNumStones(currentPit) > 0){
                game.move(currentPit);
                updateGUI();
                updateCurrentPlayerLabel();
                if (game.isGameOver()) {
                    handleGameOver();
                }
            }
        } catch (InvalidMoveException e) {
            JOptionPane.showMessageDialog(this, "Invalid move: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (PitNotFoundException e) {
            System.out.println("Invalid pit: " + e.getMessage());
        }
    }

    private void handleGameOver() {
        try {
            Player winner = game.getWinner();
            if (winner != null) {
                JOptionPane.showMessageDialog(this, winner.getName() 
                + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
                updateProfiles(winner);
            } else {
                JOptionPane.showMessageDialog(this, "It's a tie!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
            }
            checkGameState();
        } catch (GameNotOverException e) {
            e.printStackTrace(); 
            JOptionPane.showMessageDialog(this, "Error determining the winner.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateProfiles(Player winner){
        if(winner == playerOne && currentGame == 1){
            playerOne.getUserProfile().incrementKalahGames();
            playerOne.getUserProfile().incrementKalahWins();
            playerTwo.getUserProfile().incrementKalahGames();
        } else if(winner == playerTwo && currentGame == 1){
            playerTwo.getUserProfile().incrementKalahGames();
            playerTwo.getUserProfile().incrementKalahWins();
            playerOne.getUserProfile().incrementKalahGames();  
        } else if(winner == playerOne && currentGame == 2){
            playerOne.getUserProfile().incrementAyoGames();
            playerOne.getUserProfile().incrementAyoWins();
            playerTwo.getUserProfile().incrementAyoGames();
        } else if(winner == playerTwo && currentGame == 2){
            playerTwo.getUserProfile().incrementAyoGames();
            playerTwo.getUserProfile().incrementAyoWins();
            playerOne.getUserProfile().incrementAyoGames();  
        }
        updatePlayerOneInfo();
        updatePlayerTwoInfo();
    }

    private void checkGameState() {
        int selection = 0;
        JOptionPane gameOver = new JOptionPane();
        String congrats = "Well done! Do you want to play another game?";
        String button = "Play Again?";
        if (game.isGameOver()) {
            selection = gameOver.showConfirmDialog(null,congrats,button,JOptionPane.YES_NO_OPTION); 
            if (selection == JOptionPane.NO_OPTION) {
                System.exit(0);
            } else {
                newGame();
            }
        }
    }
    private void makeMenu() {
        menuBar = new JMenuBar();
        JMenu menu = new JMenu("A submenu");
        JMenuItem saveGame = new JMenuItem("Save Game");
        saveGame.addActionListener(e -> saveGame(e));
        JMenuItem loadGame = new JMenuItem("Load Game");
        loadGame.addActionListener(e -> loadGame(e));
        menu.add(saveGame);
        menu.add(loadGame);
        menuBar.add(menu);
    }

    protected void newGame() {
        game.startNewGame();
        game.setPlayers(playerOne, playerTwo);
        game.setCurrentPlayer(playerOne);
        updateCurrentPlayerLabel();
        updatePlayerOneStore();
        updatePlayerTwoStore(); 
        updateGUI(); 
    } 

    private void saveGame(ActionEvent e) {
        String filename = JOptionPane.showInputDialog("Please enter a file name: ");
        File assetsDir = new File("assets");
        if (!assetsDir.exists()) {
            assetsDir.mkdirs(); 
        }
        try {
            Saver.saveObject(game, filename);
            JOptionPane.showMessageDialog(frame, "Game saved successfully!");
         } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error saving the game.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadGame(ActionEvent e) {
        JFileChooser fileChooser = new JFileChooser();
        int userChoice = fileChooser.showOpenDialog(frame);

        if (userChoice == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                game = (MancalaGame) Saver.loadObject(file.getName());
                Player tempPlayer = game.getCurrentPlayer();
                game.setPlayers(playerOne, playerTwo);
                game.setCurrentPlayer(tempPlayer);
                updateGUI();
                updatePlayerOneStore();
                updatePlayerTwoInfo(); 
                updateCurrentPlayerLabel();
                JOptionPane.showMessageDialog(frame, "Game loaded successfully!");
            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(frame, "Error loading the game.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
