package tetris.model;

/**
 * Representa una pieza del Tetris.
 * Cada pieza tiene una forma (matriz), posición (x,y) y color.
 */
public class Tetromino {
    // Matriz que representa la forma de la pieza
    private int[][] shape;
    // Posición en el tablero
    private int x, y;
    // Color de la pieza (índice)
    private final int color;

    public Tetromino(int[][] shape, int color) {
        this.shape = shape;
        this.color = color;
        // Posición inicial (centro-superior del tablero)
        this.x = 4; // centro (asumiendo tablero de ancho 10)
        this.y = 0; // parte superior
    }

    // Métodos de movimiento
    public void moveLeft() {
        x--;
    }

    public void moveRight() {
        x++;
    }

    public void moveDown() {
        y++;
    }

    // Rotación de la pieza (sentido horario)
    public void rotate() {
        int[][] rotated = new int[shape[0].length][shape.length];
        for (int i = 0; i < shape.length; i++) {
            for (int j = 0; j < shape[0].length; j++) {
                rotated[j][shape.length - 1 - i] = shape[i][j];
            }
        }
        shape = rotated;
    }

    // Getters necesarios
    public int[][] getShape() {
        return shape;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getColor() {
        return color;
    }

    // Setters para posición
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    // Método para obtener una copia de la pieza
    public Tetromino copy() {
        int[][] shapeCopy = new int[shape.length][];
        for (int i = 0; i < shape.length; i++) {
            shapeCopy[i] = shape[i].clone();
        }
        Tetromino copy = new Tetromino(shapeCopy, this.color);
        copy.x = this.x;
        copy.y = this.y;
        return copy;
    }
}
