public class graphe {
    private int n; // nombre de sommets
    private int[][] x; // matrice d'adjacence

    public graphe(int n) {
        this.n = n;
        this.x = new int[n][n];
    }

    public void ajouterArete(int u, int v) {
        x[u][v] = 1;
        x[v][u] = 1;
    }

    public boolean sontVoisins(int u, int v) {
        return x[u][v] == 1;
    }

    public int getN() {
        return n;
    }
}
