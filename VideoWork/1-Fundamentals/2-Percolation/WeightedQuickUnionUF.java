/******************************************************************************
 * Data files:   https://algs4.cs.princeton.edu/15uf/tinyUF.txt
 *               https://algs4.cs.princeton.edu/15uf/mediumUF.txt
 *               https://algs4.cs.princeton.edu/15uf/largeUF.txt
 ******************************************************************************/

import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.Stopwatch;

/**
 * 带权并查集
 * @author decade
 */

public class WeightedQuickUnionUF {
    private int[] parent;   // i 的双亲
    private int[] size;     // 以 i 为根的子树包含元素的个数
    private int count;      // 集合的个数

    /**
     * <p>初始化一个空的并查集数据结构，包含 {@code 0} 到 {@code n-1} 共 {@code n} 个元素。
     * 初始化时，为每个元素分配一个仅包含自己的集合。</p>
     * @param n 元素的个数
     * @exception IllegalArgumentException if {@code n < 0}
     */
    public WeightedQuickUnionUF(int n) {
        if (n < 0)
            throw new IllegalArgumentException("ERROR:[参数不合法]元素个数不能为负");
        parent = new int[n];
        size = new int[n];
        count = n;
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
    }

    // 验证 p 是合法的下标
    private void validate(int p) {
        int n = parent.length;
        if (p < 0 || p >= n)
            throw new IllegalArgumentException("ERROR:[下标不合法]" + p + "不在 0 和 " + (n-1) +" 之间");
    }

    /**
     * 返回集合的数量。
     *
     * @return 集合数量（{@code 1} ～ {@code n} 之间）
     */
    public int count() {
        return count;
    }

    /**
     * 返回包含元素 {@code p} 的集合的根元素
     *
     * @param p 一个元素
     * @return 包含元素 {@code p} 的集合的根元素
     * @exception IllegalArgumentException 必须满足 {@code 0 <= p < n}
     */
    public int find(int p) {
        validate(p);
        while (p != parent[p])
            p = parent[p];
        return p;
    }

    public int findWithPathCompression(int p) {
        validate(p);
        int root = p;
        while (root != parent[root])
            root = parent[root];
        while (p != root) {
            int newP = parent[p];
            parent[p] = root;
            p = newP;
        }
        return root;
    }

    /**
     * 如果两个元素属于同一个集合集返回 {@code true}。
     *
     * @deprecated 可以替换为调用两次 {@link #find(int)}
     * @param p 一个元素
     * @param q 另一个元素
     * @return 如果 {@code p} 和 {@code q} 属于同一集合就返回 {@code true}；
     *         其他情况下返回 {@code false}；
     * @exception IllegalArgumentException 必须同时满足
     *            {@code 0 <= p < n} 和 {@code 0 <= q < n}
     */
    @Deprecated
    public boolean connected(int p, int q) {
        return find(p) == find(q);
    }

    /**
     * 将包含元素 {@code p} 的集合与包含元素 {@code q} 的集合合并。
     *
     * @param p 一个元素
     * @param q 另一个元素
     * @exception IllegalArgumentException 必须同时满足
     *            {@code 0 <= p < n} 和 {@code 0 <= q < n}
     */
    public void union(int p, int q) {
        int rootP = find(p);
        int rootQ = find(q);
        if (rootP == rootQ)
            return;

        // 将小的根加入大的根中
        if (size[rootP] < size[rootQ]) {
            parent[rootP] = rootQ;
            size[rootQ] += size[rootP];
        } else {
            parent[rootQ] = rootP;
            size[rootP] += size[rootQ];
        }
        count--;
    }

    public static void main(String[] args) {
        int n = StdIn.readInt();
        Stopwatch initTimer = new Stopwatch();
        WeightedQuickUnionUF uf = new WeightedQuickUnionUF(n);
        double time = initTimer.elapsedTime();
        StdOut.println("Initialize time is " + time + " seconds.");
        Stopwatch unionTimer = new Stopwatch();
        while (!StdIn.isEmpty()) {
            int p = StdIn.readInt();
            int q = StdIn.readInt();
            if (uf.find(p) == uf.find(q)) continue;
            uf.union(p, q);
            // StdOut.println(p + " " + q);
        }
        time = unionTimer.elapsedTime();
        StdOut.println(uf.count() + " components," + n + " elements took " + time + " seconds.");
    }
}
