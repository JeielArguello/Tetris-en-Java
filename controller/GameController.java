package tetris.controller;

import javax.swing.Timer;
import tetris.model.GameModel;
import tetris.view.GameView;
import tetris.sound.SoundManager;

/**
 * Controlador principal del juego. 
 * Maneja el ciclo del juego y los eventos de usuario.
 */

public class GameController {

    private final GameModel model;
    private final GameView view;
    private Timer timer;
    private int tickDelay = 500; // ms

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
        initTimer();
    }

    private void initTimer() {
        timer = new Timer(tickDelay, e -> step());
        timer.setInitialDelay(0);
    }

    public void start() {
        timer.start();
    }

    public void pause() {
        timer.stop();
    }

    public void resume() {
        timer.start();
    }

    public void stop() {
        timer.stop();
    }

    public void setTickDelay(int ms) {
        this.tickDelay = ms;
        timer.setDelay(ms);
    }

    /**
     * Soft drop desde la UI: intenta bajar la pieza una fila y repintar.
     */
    public void softDrop() {
        model.moveCurrentPieceDown();
        view.repaintBoard();
    }

    /**
     * Alterna pausa/resume del juego.
     */
    public void togglePause() {
        if (timer.isRunning()) {
            timer.stop();
        } else {
            timer.start();
        }
    }

    private void step() {
        if (model.isGameOver()) {
            stop();
            SoundManager.getInstance().playGameOver();
            view.showGameOver();
            return;
        }

        boolean moved = model.moveCurrentPieceDown();
        if (!moved) {
            SoundManager.getInstance().playTouchFloor();
            model.lockCurrentPiece();
            int lines = model.clearFullLines();
            if (lines > 0) {
                SoundManager.getInstance().playLineClear();
                model.updateScore(lines);
            }
            model.spawnNextPiece();
        }

        view.repaintBoard();
    }

    // métodos de entrada desde la UI
    public void moveLeft() { 
        if (model.moveLeft()) {
            SoundManager.getInstance().playMove();
            view.repaintBoard();
        }
    }
    
    public void moveRight() { 
        if (model.moveRight()) {
            SoundManager.getInstance().playMove();
            view.repaintBoard();
        }
    }
    
    public void rotate() { 
        if (model.rotate()) {
            SoundManager.getInstance().playMove();
            view.repaintBoard();
        }
    }
    
    public void hardDrop() { 
        model.hardDrop();
        SoundManager.getInstance().playTouchFloor();
        view.repaintBoard();
    }
}
