import java.awt.*;
import javax.swing.*;

public class GridCanvas extends JPanel {
    private final int cellSize = 10;
    private final GameOfLife gol;


    public GridCanvas(GameOfLife gol) {
        this.gol = gol;

        setPreferredSize(new Dimension(gol.getW() * cellSize, gol.getH() * cellSize));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < gol.getW(); i++) {
            for (int j = 0; j < gol.getH(); j++) {
                g.setColor(gol.getCell(i, j) == 1 ? Color.WHITE : Color.BLACK);
                g.fillRect(i * cellSize, j * cellSize, cellSize, cellSize);
            }
        }
    }
}