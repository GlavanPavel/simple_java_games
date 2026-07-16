import java.util.Random;

public class GameOfLife {
    private final int[][] currentGen;
    private final int[][] nextGen;
    private final int w, h;

    // constructor with no params
    GameOfLife() {
        this.w = 50;
        this.h = 50;

        this.currentGen = new int[w][h];
        this.nextGen = new int[w][h];

        makeRandomList(this.currentGen);
    }

    // constructor with params
    GameOfLife(int w, int h) {
        this.w = w;
        this.h = h;

        this.currentGen = new int[w][h];
        this.nextGen = new int[w][h];

        makeRandomList(this.currentGen);
    }

    private void changeCurrentGen() {
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                this.currentGen[i][j] = this.nextGen[i][j];
            }
        }
    }

    private void nextGeneration() {
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                int val = this.currentGen[i][j];
                int neighbours = calculateNeighbours(i, j);
                if (val == 1 && (neighbours < 2 || neighbours > 3))
                    val = 0;
                else if (val == 0 && neighbours == 3)
                    val = 1;

                this.nextGen[i][j] = val;
            }
        }
    }

    private int calculateNeighbours(int x, int y) {
        int neigh = 0;
        for (int i = -1; i < 2; i++) {
            for (int j = -1; j < 2; j++) {
                neigh += this.currentGen[(x + i + w) % w][(y + j + h) % h];
            }
        }
        neigh -= this.currentGen[x][y];
        return neigh;
    }

    private void makeRandomList(int[][] arr) {
        Random rand = new Random();
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                // random int 0 or 1
                arr[i][j] = rand.nextInt(2);
            }
        }
    }

    public void step() {
        this.nextGeneration();
        this.changeCurrentGen();
    }

    public int getW() {
        return this.w;
    }

    public int getH() {
        return this.h;
    }

    public int getCell(int i, int j) {
        return this.currentGen[i][j];
    }
}
