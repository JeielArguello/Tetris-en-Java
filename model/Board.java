package tetris.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa el tablero del juego Tetris.
 * Implementa patrón Observer personalizado para notificar cambios a la vista.
 */
public class Board {
    private final List<BoardObserver> observers = new ArrayList<>();
    private final int[][] grid;
    private final int rows;
    private final int cols;
    
    // Constantes para el tablero
    public static final int EMPTY = 0;
    public static final int BORDER = -1;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new int[rows][cols];
        initializeGrid();
    }

    /**
     * Agrega un observador al tablero
     */
    public void addObserver(BoardObserver observer) {
        observers.add(observer);
    }

    /**
     * Elimina un observador del tablero
     */
    public void removeObserver(BoardObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notifica a todos los observadores que el tablero cambió
     */
    private void notifyObservers() {
        for (BoardObserver observer : observers) {
            observer.onBoardChanged(this);
        }
    }

    private void initializeGrid() {
        // Inicializar tablero vacío
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                grid[row][col] = EMPTY;
            }
        }
    }

    /**
     * Verifica si una pieza puede moverse a una posición
     */
    public boolean isValidMove(Tetromino tetromino, int newX, int newY) {
        int[][] shape = tetromino.getShape();
        
        for (int row = 0; row < shape.length; row++) {
            for (int col = 0; col < shape[row].length; col++) {
                if (shape[row][col] != 0) {
                    int x = newX + col;
                    int y = newY + row;
                    
                    // Verificar límites del tablero
                    if (x < 0 || x >= cols || y < 0 || y >= rows) {
                        return false;
                    }
                    
                    // Verificar colisión con otras piezas
                    if (grid[y][x] != EMPTY) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * Fija una pieza en el tablero
     */
    public void lockPiece(Tetromino tetromino) {
        int[][] shape = tetromino.getShape();
        int color = tetromino.getColor();
        
        for (int row = 0; row < shape.length; row++) {
            for (int col = 0; col < shape[row].length; col++) {
                if (shape[row][col] != 0) {
                    grid[tetromino.getY() + row][tetromino.getX() + col] = color;
                }
            }
        }
        
        notifyObservers();
    }

    /**
     * Elimina las líneas completas y retorna cantidad eliminada
     */
    public int clearLines() {
        int linesCleared = 0;
        
        for (int row = rows - 1; row >= 0; row--) {
            if (isLineComplete(row)) {
                clearLine(row);
                shiftLinesDown(row);
                linesCleared++;
                row++; // Revisar la misma posición de nuevo
            }
        }
        
        if (linesCleared > 0) {
            notifyObservers();
        }
        
        return linesCleared;
    }

    private boolean isLineComplete(int row) {
        for (int col = 0; col < cols; col++) {
            if (grid[row][col] == EMPTY) {
                return false;
            }
        }
        return true;
    }

    private void clearLine(int row) {
        for (int col = 0; col < cols; col++) {
            grid[row][col] = EMPTY;
        }
    }

    private void shiftLinesDown(int clearedRow) {
        for (int row = clearedRow - 1; row >= 0; row--) {
            for (int col = 0; col < cols; col++) {
                grid[row + 1][col] = grid[row][col];
                grid[row][col] = EMPTY;
            }
        }
    }

    /**
     * Verifica si el juego ha terminado (piezas llegan arriba)
     */
    public boolean isGameOver() {
        // Si hay piezas en la fila superior, el juego termina
        for (int col = 0; col < cols; col++) {
            if (grid[0][col] != EMPTY) {
                return true;
            }
        }
        return false;
    }

    // Getters necesarios para la vista
    public int[][] getGrid() {
        return grid;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }
        
    
}
