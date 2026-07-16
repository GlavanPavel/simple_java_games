import javax.swing.*;

public class GameController {
    private final int delay;
    private final GridCanvas gc;
    private final GameOfLife gol;
    private Timer timer;

    GameController(GridCanvas gc, GameOfLife gol, int delay) {
        this.delay = delay;
        this.gc = gc;
        this.gol = gol;

        this.timer = new Timer(delay, e -> {
            gol.step();
            gc.repaint();
        });
    }

    public void start() {
        timer.start();
    }

    public void stop() {
        timer.stop();
    }
}
