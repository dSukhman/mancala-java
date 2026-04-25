package mancala;
import java.io.Serializable;

public class Store implements Countable, Serializable { 
    private static final long serialVersionUID = 1L;
    private Player owner;
    private int totalStones;

    public Store() {
        owner = null;
        totalStones = 0;
    }

    public int emptyStore() {
        final int stonesInStore = totalStones;
        totalStones = 0;
        return stonesInStore;
    }

    public Player getOwner() {
        return owner;
    }

    public int getTotalStones() {
        return totalStones;
    }

    public void setOwner(final Player player) {
        owner = player;
    }

    @Override
    public int getStoneCount() {
        return totalStones;
    }

    @Override
    public void addStone() {
        totalStones++;
    }

    @Override
    public void addStones(final int numToAdd) {
        totalStones += numToAdd;
    }

    @Override
    public int removeStones() {
        final int stonesRemoved = totalStones;
        totalStones = 0;
        return stonesRemoved;
    }

    @Override
    public String toString() {
        return "Store: " + totalStones + " stones";
    }
}