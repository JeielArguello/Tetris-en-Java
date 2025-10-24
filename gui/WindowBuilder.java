package tetris.gui;


import helper_classes.CustomFontLoader;
import helper_classes.OnClickEventHelper;
import helper_classes.RoundedBorder;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import tetris.app.TetrisApp;

public class WindowBuilder {
  public static void main(String[] args) {

     JFrame frame = new JFrame("Tetris");
     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     frame.setSize(512, 285);
     int frameheight = frame.getHeight();
     int frameWidth = frame.getWidth();
     JPanel panel = new JPanel();
     panel.setLayout(null);
     panel.setBackground(Color.decode("#f4c064"));

     JLabel titulo = new JLabel("Tetris");
     titulo.setBounds(211, 10, 90, 30);
     titulo.setFont(CustomFontLoader.loadFont("./resources/fonts/Lexend.ttf", 24));
     titulo.setForeground(Color.decode("#000"));
     panel.add(titulo);

     JButton empezarBotton = new JButton("Empezar a jugar");
     empezarBotton.setBounds((frameWidth/2)-120, 78, 240, 32);
     empezarBotton.setBackground(Color.decode("#bca8e4"));
     empezarBotton.setForeground(Color.decode("#000"));
     empezarBotton.setFont(CustomFontLoader.loadFont("./resources/fonts/Lexend.ttf", 14));
     empezarBotton.setBorder(new RoundedBorder(4, Color.decode("#3d364a"), 1));
  empezarBotton.setFocusPainted(false);
  OnClickEventHelper.setOnClickColor(empezarBotton, Color.decode("#7c6f97"), Color.decode("#bca8e4"));
  empezarBotton.addActionListener(e -> {
      frame.dispose(); // Cierra la ventana principal
      TetrisApp.startGame();
  });
  panel.add(empezarBotton);

     JButton cargarBotton = new JButton("Cargar partida");
     cargarBotton.setBounds(136, 137, 240, 32);
     cargarBotton.setBackground(Color.decode("#bca8e4"));
     cargarBotton.setForeground(Color.decode("#000"));
     cargarBotton.setFont(CustomFontLoader.loadFont("./resources/fonts/Lexend.ttf", 14));
     cargarBotton.setBorder(new RoundedBorder(4, Color.decode("#3d364a"), 1));
     cargarBotton.setFocusPainted(false);
     OnClickEventHelper.setOnClickColor(cargarBotton, Color.decode("#7c6f97"), Color.decode("#bca8e4"));
     panel.add(cargarBotton);

     JButton salirBotton = new JButton("Salir");
     salirBotton.setBounds(136, 192, 240, 32);
     salirBotton.setBackground(Color.decode("#bca8e4"));
     salirBotton.setForeground(Color.decode("#000"));
     //salirBotton.setFont(CustomFontLoader.loadFont("./resources/fonts/Lexend.ttf", 14));
     salirBotton.setBorder(new RoundedBorder(4, Color.decode("#3d364a"), 1));
  salirBotton.setFocusPainted(false);
  OnClickEventHelper.setOnClickColor(salirBotton, Color.decode("#7c6f97"), Color.decode("#bca8e4"));
  // cerrar la aplicación al pulsar Salir
  salirBotton.addActionListener(e -> System.exit(0));
  panel.add(salirBotton);

     frame.add(panel);
     frame.setVisible(true);

  }
}