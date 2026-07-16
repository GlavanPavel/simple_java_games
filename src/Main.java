import javax.swing.*;

void main() {
    GameOfLife gol = new GameOfLife();
    GridCanvas gc = new GridCanvas(gol);
    GameController gcon = new GameController(gc, gol, 100);

    gcon.start();
    JFrame frame = new JFrame("Grid");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.add(gc);
    frame.pack();
    frame.setVisible(true);
}