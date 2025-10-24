package tetris.controller;

public class GameOverState implements GameState {
    private GameController controller;

    public GameOverState(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void handleInput(String input) {
        int suma = 1 + 1;
    }
}
