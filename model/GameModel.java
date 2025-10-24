package tetris.model;

/**
 * Modelo del juego. Mantiene el estado global y expone el tablero (Board).
 * Actualmente muchas operaciones están como placeholders para que los alumnos
 * completen la lógica del juego.
 */
public class GameModel {

    private int score = 0;
    private boolean gameOver = false;
    private final Board board;
    private Tetromino currentPiece;
    private Tetromino nextPiece;

    public GameModel() {
        // estado inicial simple
        // Crear un tablero por defecto (20 filas x 10 columnas)
        this.board = new Board(20, 10);
        this.nextPiece = TetrominoFactory.createRandom();
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean moveCurrentPieceDown() {
        if (currentPiece == null) {
            // Si no hay pieza activa, generar una
            spawnNextPiece();
            return true;
        }

        int newX = currentPiece.getX();
        int newY = currentPiece.getY() + 1;
        if (board.isValidMove(currentPiece, newX, newY)) {
            currentPiece.setY(newY);
            return true;
        }
        return false;
    }

    public void lockCurrentPiece() {
        if (currentPiece != null) {
            board.lockPiece(currentPiece);
            currentPiece = null;
        }
    }

    public int clearFullLines() {
        return board.clearLines();
    }

    public void spawnNextPiece() {
        this.currentPiece = nextPiece;
        this.nextPiece = TetrominoFactory.createRandom();

        // Si la pieza no cabe al nacer, marcar game over
        if (!board.isValidMove(currentPiece, currentPiece.getX(), currentPiece.getY())) {
            this.gameOver = true;
        }
    }
    public Tetromino getNextPiece() {
        return nextPiece;
    }

    /**
     * Retorna el tablero asociado al modelo.
     */
    public Board getBoard() {
        return board;
    }

    public void updateScore(int linesCleared) {
        // ejemplo simple: 100 puntos por línea
        score += linesCleared * 100;
    }

    public int getScore() {
        return score;
    }

    

    public boolean moveLeft() {
        if (currentPiece == null) {
            spawnNextPiece();
            return false;
        }
        int newX = currentPiece.getX() - 1;
        int newY = currentPiece.getY();
        if (board.isValidMove(currentPiece, newX, newY)) {
            currentPiece.setX(newX);
            return true;
        }
        return false;
    }

    public boolean moveRight() {
        if (currentPiece == null) {
            spawnNextPiece();
            return false;
        }
        int newX = currentPiece.getX() + 1;
        int newY = currentPiece.getY();
        if (board.isValidMove(currentPiece, newX, newY)) {
            currentPiece.setX(newX);
            return true;
        }
        return false;
    }

    public boolean rotate() {
        if (currentPiece == null) {
            spawnNextPiece();
            return false;
        }
        Tetromino copy = currentPiece.copy();
        copy.rotate();
        if (board.isValidMove(copy, copy.getX(), copy.getY())) {
            currentPiece.rotate();
            return true;
        }
        return false;
    }

    public void hardDrop() {
        if (currentPiece == null) {
            spawnNextPiece();
            return;
        }
        // mover hacia abajo hasta que no pueda
        while (moveCurrentPieceDown()) {
            // vacio: loop
        }
        // fijar y generar siguiente
        lockCurrentPiece();
        int lines = clearFullLines();
        updateScore(lines);
        spawnNextPiece();
    }

    public Tetromino getCurrentPiece() {
        return currentPiece;
    }
}
