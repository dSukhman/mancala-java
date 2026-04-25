package mancala;

import java.io.Serializable;

public class Player implements Serializable{
    private static final long serialVersionUID = 1L;

    private UserProfile userProfile;
    private String playerName;
    private transient Store playerStore;

    public Player(){
        userProfile = new UserProfile("Player");
        setName("Player");
    }

    public Player(final String name){
        userProfile = new UserProfile(name);
        setName(name);
    }

    public String getName() {
        return playerName;
    }

    public Store getStore() {
        return playerStore;
    }

    public int getStoreCount() {
        int storeCount = 0;
        if (playerStore != null) {
            storeCount = playerStore.getTotalStones();
        }
        return storeCount;
    }

   public final void setName(final String name) {
        this.playerName = name;
        userProfile.setUserName(name);
    }
    
    public void setStore(final Store store) {
        this.playerStore = store;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(final UserProfile profile) {
        this.userProfile = profile;
    }

    @Override
    public String toString() {
        return "Player: " + playerName;
    }
} 
