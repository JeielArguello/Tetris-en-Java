package tetris.controller;

public class PlayingState implements GameState {
    private GameController controller;

    public PlayingState(GameController controller) {
        this.controller = controller;
    }

    @Override
    public void handleInput(String input) {
        // Lógica para manejar input en estado jugando
    }
}
