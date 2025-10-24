package tetris.view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.*;
import tetris.controller.GameController;
import tetris.model.Board;
import tetris.model.BoardObserver;
import tetris.model.GameModel;

public class GameView extends JFrame implements BoardObserver {

    private final GameModel model;
    private GameController controller;
    private JPanel boardPanel;
    private JPanel nextPanel;

    public GameView(GameModel model) {
        super("Tetris - Juego");
        this.model = model;
        initUI();
    }

    private void initUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setSize(340, 600); // ancho ajustado para panel lateral
        setLocationRelativeTo(null);

        boardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Fondo
                g.setColor(Color.DARK_GRAY);
                g.fillRect(0, 0, getWidth(), getHeight());

                // Dibujar el tablero si existe
                Board board = model.getBoard();
                if (board != null) {
                    int[][] grid = board.getGrid();
                    int rows = board.getRows();
                    int cols = board.getCols();

                    if (rows > 0 && cols > 0) {
                        int cellW = Math.max(1, getWidth() / cols);
                        int cellH = Math.max(1, getHeight() / rows);

                        // Dibujar celdas (bloques ya fijos)
                        for (int r = 0; r < rows; r++) {
                            for (int c = 0; c < cols; c++) {
                                int val = grid[r][c];
                                if (val == Board.EMPTY) {
                                    // celdas vacías: color más oscuro
                                    g.setColor(Color.BLACK);
                                } else if (val == Board.BORDER) {
                                    g.setColor(Color.GRAY);
                                } else {
                                    // valor positivo -> color de pieza (mapa simple)
                                    g.setColor(colorForValue(val));
                                }

                                int x = c * cellW;
                                int y = r * cellH;
                                g.fillRect(x, y, cellW, cellH);

                                // borde de celda
                                g.setColor(Color.DARK_GRAY);
                                g.drawRect(x, y, cellW, cellH);
                            }
                        }

                        // Dibujar la pieza actual (si existe) encima del grid
                        tetris.model.Tetromino current = model.getCurrentPiece();
                        if (current != null) {
                            int[][] shape = current.getShape();
                            int px = current.getX();
                            int py = current.getY();
                            Color pieceColor = colorForValue(current.getColor());
                            g.setColor(pieceColor);
                            for (int sr = 0; sr < shape.length; sr++) {
                                for (int sc = 0; sc < shape[sr].length; sc++) {
                                    if (shape[sr][sc] != 0) {
                                        int cellX = (px + sc) * cellW;
                                        int cellY = (py + sr) * cellH;
                                        g.fillRect(cellX, cellY, cellW, cellH);
                                        g.setColor(Color.DARK_GRAY);
                                        g.drawRect(cellX, cellY, cellW, cellH);
                                        g.setColor(pieceColor);
                                    }
                                }
                            }
                        }

                    }
                } else {
                    g.setColor(Color.LIGHT_GRAY);
                    g.drawString("Tablero no disponible", 20, 20);
                }

                // Puntaje
                g.setColor(Color.WHITE);
                g.drawString("Score: " + model.getScore(), 10, 20);
            }

            private Color colorForValue(int v) {
                // Mapa sencillo de valores int a colores. Los tetrominos pueden usar
                // índices de color >0. Ajustar según implementación real.
                switch (v % 7) {
                    case 1: return Color.CYAN;
                    case 2: return Color.BLUE;
                    case 3: return Color.ORANGE;
                    case 4: return Color.YELLOW;
                    case 5: return Color.GREEN;
                    case 6: return Color.MAGENTA;
                    default: return Color.RED;
                }
            }
        };

        add(boardPanel, BorderLayout.CENTER);
        nextPanel = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(80, 600); // ancho fijo, alto igual al frame
            }
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.LIGHT_GRAY);
                g.fillRect(0, 0, getWidth(), getHeight());

                tetris.model.Tetromino next = model.getNextPiece();
                if (next != null) {
                    int[][] shape = next.getShape();
                    Color pieceColor = colorForValue(next.getColor());
                    g.setColor(pieceColor);
                    // Escalar para que ocupe la mayor parte del panel
                    int maxShapeW = shape[0].length;
                    int maxShapeH = shape.length;
                    int margin = 12;
                    int cellSize = Math.min((getWidth() - 2 * margin) / maxShapeW, (getHeight() - 2 * margin) / maxShapeH);
                    int offsetX = (getWidth() - (maxShapeW * cellSize)) / 2;
                    int offsetY = (getHeight() - (maxShapeH * cellSize)) / 2;
                    for (int r = 0; r < maxShapeH; r++) {
                        for (int c = 0; c < maxShapeW; c++) {
                            if (shape[r][c] != 0) {
                                int x = offsetX + c * cellSize;
                                int y = offsetY + r * cellSize;
                                g.fillRect(x, y, cellSize, cellSize);
                                g.setColor(Color.DARK_GRAY);
                                g.drawRect(x, y, cellSize, cellSize);
                                g.setColor(pieceColor);
                            }
                        }
                    }
                }
                g.setColor(Color.BLACK);
                g.drawString("Next", 10, 30);
            }

            private Color colorForValue(int v) {
                switch (v % 7) {
                    case 1: return Color.CYAN;
                    case 2: return Color.BLUE;
                    case 3: return Color.ORANGE;
                    case 4: return Color.YELLOW;
                    case 5: return Color.GREEN;
                    case 6: return Color.MAGENTA;
                    default: return Color.RED;
                }
            }
        };
        add(nextPanel, BorderLayout.EAST);

        // Al cerrar la ventana nos aseguramos de detener el controlador (timer)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (controller != null) {
                    controller.stop();
                }
                // permitir que la ventana se cierre (DISPOSE_ON_CLOSE configurado)
            }
        });
    }

    public void setController(GameController controller) {
        this.controller = controller;
        // Registrar la vista como observador del tablero una vez que la vista
        // está completamente inicializada y el controlador ha sido asociado.
        Board board = model.getBoard();
        if (board != null) {
            board.addObserver(this);
        }
        // Añadir atajos de teclado para controlar el juego
        setupKeyBindings();
    }

    private void setupKeyBindings() {
        InputMap im = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getRootPane().getActionMap();

        im.put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
        am.put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) controller.moveLeft();
            }
        });

        im.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
        am.put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) controller.moveRight();
            }
        });

        im.put(KeyStroke.getKeyStroke("UP"), "rotate");
        am.put("rotate", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) controller.rotate();
            }
        });

        im.put(KeyStroke.getKeyStroke("DOWN"), "softDrop");
        am.put("softDrop", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) controller.softDrop();
            }
        });

        im.put(KeyStroke.getKeyStroke("SPACE"), "hardDrop");
        am.put("hardDrop", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) controller.hardDrop();
            }
        });

        // P para pausar/reanudar
        im.put(KeyStroke.getKeyStroke('P'), "togglePause");
        am.put("togglePause", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (controller != null) controller.togglePause();
            }
        });
    }

    public void repaintBoard() {
    boardPanel.repaint();
    nextPanel.repaint();
    }

    public void showGameOver() {
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + model.getScore());
    }

    public void showWindow() {
        setVisible(true);
    }

    @Override
    public void onBoardChanged(Board board) {
        // Asegurarnos de ejecutar la actualización de la UI en el hilo de la EDT
        SwingUtilities.invokeLater(this::repaintBoard);
    }
}
