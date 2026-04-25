package mancala;
import java.io.Serializable;

public class UserProfile implements Serializable{
    private static final long serialVersionUID = 1L; 
    private String userName;
    private int numKalahGames;
    private int numAyoGames;
    private int numKalahWins;
    private int numAyoWins;
  
    public UserProfile(final String name) {        
        setUserName(name);
        this.numKalahGames = 0;
        this.numAyoGames = 0;
        this.numKalahWins = 0;
        this.numAyoWins = 0;
    }

    public String getUserName() {
        return userName;
    }

    public int getNumKalahGames() {
        return numKalahGames;
    }

    public int getNumAyoGames() {
        return numAyoGames;
    }

    public int getNumKalahWins() {
        return numKalahWins;
    }

    public int getNumAyoWins() {
        return numAyoWins;
    }


    public void incrementKalahGames() {
        numKalahGames++;
    }

    public void incrementAyoGames() {
        numAyoGames++;
    }

    public void incrementKalahWins() {
        numKalahWins++;
    }

    public void incrementAyoWins() {
        numAyoWins++;
    }

    public final void setUserName(final  String name) {
        this.userName = name;
    }

}