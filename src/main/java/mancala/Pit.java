package mancala;
import java.io.Serializable;

public class Pit implements Countable, Serializable{ 
    private static final long serialVersionUID = 1L;

    private int stoneCount;

    public Pit() {
        stoneCount = 0;
    }

    @Override
    public int getStoneCount() {
        return stoneCount;
    }

    @Override
    public void addStone() {
        stoneCount++;
    }

    @Override
    public void addStones(final int numToAdd) {
        stoneCount += numToAdd;
    }

    @Override
    public int removeStones() {
        final int stonesRemoved = stoneCount;
        stoneCount = 0;
        return stonesRemoved;
    }

    @Override
    public String toString() {
        return stoneCount + " stones";
    }
}