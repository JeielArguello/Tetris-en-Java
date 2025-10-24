package tetris.app;

import javax.swing.SwingUtilities;
import tetris.controller.GameController;
import tetris.model.GameModel;
import tetris.view.GameView;

public class TetrisApp {

    /**
     * Método de utilidad para que la UI (WindowBuilder) pueda iniciar el juego.
     */
    public static void startGame() {
        SwingUtilities.invokeLater(() -> {
            // 1. Crear modelo y vista mínima
            GameModel model = new GameModel();
            GameView view = new GameView(model);

            // 2. Crear controlador y conectar MVC
            GameController controller = new GameController(model, view);
            view.setController(controller);

            // 3. Mostrar la ventana del juego
            view.showWindow();

            // 4. Iniciar el loop (Timer)
            controller.start();
        });
    }

    public static void main(String[] args) {
        // para ejecutar directamente desde esta clase
        startGame();
    }
}