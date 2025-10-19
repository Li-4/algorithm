import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.WeightedQuickUnionUF;

public class Percolation {
    private WeightedQuickUnionUF percUF;
    private WeightedQuickUnionUF headUF;
    private boolean[][] grid;
    private int count;
    private int n;

    // creates n-by-n grid, with all sites initially blocked
    public Percolation(int n) {
        if (n <= 0)
            throw new IllegalArgumentException("ERROR:[参数不合法]必须为正整数");
        percUF = new WeightedQuickUnionUF(n * n + 2);
        headUF = new WeightedQuickUnionUF(n * n + 2);
        grid = new boolean[n][n];
        count = 0;
        this.n = n;
    }

    // opens the site (row, col) if it is not open already
    public void open(int row, int col) {
        validate(row, col);
        if (isOpen(row, col))
            return;
        grid[row - 1][col - 1] = true;
        count++;
        if (row == 1) {
            percUF.union(0, col);
            headUF.union(0, col);
        }
        else if (isOpen((row - 1), col)) {
            percUF.union((row-1)*n+col, (row-2)*n+col);
            headUF.union((row-1)*n+col, (row-2)*n+col);
        }

        if (row == n)
            percUF.union(n * n + 1, (row-1)*n+col);
        else if (isOpen((row + 1), col)) {
            percUF.union((row-1)*n+col, (row)*n+col);
            headUF.union((row-1)*n+col, (row)*n+col);
        }

        if ((col != 1) && isOpen(row, (col - 1))) {
            percUF.union((row-1)*n+col, (row-1)*n+col-1);
            headUF.union((row-1)*n+col, (row-1)*n+col-1);
        }

        if ((col != n) && isOpen(row, (col + 1))) {
            percUF.union((row-1)*n+col, (row-1)*n+col+1);
            headUF.union((row-1)*n+col, (row-1)*n+col+1);
        }
    }

    // is the site (row, col) open?
    public boolean isOpen(int row, int col) {
        validate(row, col);
        return grid[row - 1][col - 1];
    }

    // is the site (row, col) full?
    public boolean isFull(int row, int col) {
        validate(row, col);
        return isOpen(row, col) && (headUF.find((row - 1)*n+col) == headUF.find(0));
    }

    // returns the number of open sites
    public int numberOfOpenSites() {
        return count;
    }

    // does the system percolate?
    public boolean percolates() {
        return count >= n && percUF.find(0) == percUF.find(n * n + 1);
    }

    // 验证合法的下标
    private void validate(int row, int col) {
        if (row < 1 || row > n)
            throw new IllegalArgumentException("ERROR:[row下标不合法]" + row + "不在 1 和 " + n +" 之间");
        if (col < 1 || col > n)
            throw new IllegalArgumentException("ERROR:[col下标不合法]" + col + "不在 1 和 " + n +" 之间");
    }

    // test client (optional)
    public static void main(String[] args) {
        int n = StdIn.readInt();
        Percolation percolation = new Percolation(n);
        while (!StdIn.isEmpty()) {
            int row = StdIn.readInt();
            int col = StdIn.readInt();
            percolation.open(row, col);
            if (percolation.percolates()) {
                StdOut.println("Percolated!!!, open sites:"
                        + percolation.numberOfOpenSites());
                break;
            }
        }
    }
}
