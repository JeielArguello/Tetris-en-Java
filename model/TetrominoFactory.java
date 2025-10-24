package tetris.model;

import java.util.Random;

/**
 * Factory Method para crear las diferentes piezas del Tetris.
 */
public class TetrominoFactory {
    // Definición de las formas de las piezas
    private static final int[][][] SHAPES = {
        // I
        {{1, 1, 1, 1}},
        // O
        {{1, 1},
         {1, 1}},
        // T
        {{0, 1, 0},
         {1, 1, 1}},
        // L
        {{1, 0},
         {1, 0},
         {1, 1}},
        // J
        {{0, 1},
         {0, 1},
         {1, 1}},
        // S
        {{0, 1, 1},
         {1, 1, 0}},
        // Z
        {{1, 1, 0},
         {0, 1, 1}}
    };

    // Colores para cada tipo de pieza (índices)
    private static final int[] COLORS = {1, 2, 3, 4, 5, 6, 7};

    private static final Random random = new Random();

    /**
     * Crea una pieza específica según el tipo.
     * @param type índice de la pieza (0-6)
     * @return nueva instancia de Tetromino
     */
    public static Tetromino createTetromino(int type) {
        if (type < 0 || type >= SHAPES.length) {
            throw new IllegalArgumentException("Tipo de tetromino inválido: " + type);
        }
        return new Tetromino(SHAPES[type], COLORS[type]);
    }

    /**
     * Crea una pieza aleatoria.
     * @return nueva instancia de Tetromino al azar
     */
    public static Tetromino createRandom() {
        int type = random.nextInt(SHAPES.length);
        return createTetromino(type);
    }
}
