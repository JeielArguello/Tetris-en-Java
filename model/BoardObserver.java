package tetris.model;

/**
 * Interfaz para observadores del tablero de Tetris.
 * Reemplaza el uso de java.util.Observable que está deprecado.
 */
public interface BoardObserver {
    /**
     * Método llamado cuando el tablero cambia.
     * @param board El tablero que cambió
     */
    void onBoardChanged(Board board);
}