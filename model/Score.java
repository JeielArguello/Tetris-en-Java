package tetris.model;

public class Score {
    private int value;

    public Score() {
        value = 0;
    }

    public void add(int points) {
        value += points;
    }

    public int getValue() {
        return value;
    }
}
