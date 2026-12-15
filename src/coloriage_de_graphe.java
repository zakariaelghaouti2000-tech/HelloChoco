import java.awt.image.BufferedImage;
import java.io.IOException;

import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.variables.IntVar;


public class coloriage_de_graphe {
    int n; // nombre de sommets
    int m; // nombre de couleurs
    graphe g;  // le graphe à colorier

    public coloriage_de_graphe(graphe g, int m) {
        this.g = g;
        this.n = g.getN();
        this.m = m;
    }

    /** Renvoie la couleur (1..m) de chaque sommet, ou null s'il n'y a pas de solution. */
    public int[] colorier() {
        Model mon_modele = new Model("coloriage de graphe");
        IntVar[] vars = new IntVar[n]; // une couleur par sommet
        for(int i=0; i<n; i++){
            vars[i] = mon_modele.intVar("C_"+i, 1, m);
        }

        for(int i=0; i<n;i++){
            for(int j=i+1; j<n;j++){
                if(g.sontVoisins(i, j)){
                    mon_modele.arithm(vars[i], "!=", vars[j]).post();
                }
            }
        }
        System.out.println(mon_modele.toString());
        Solution solution = mon_modele.getSolver().findSolution();
        if (solution == null) {
            System.out.println("Aucune solution.");
            return null;
        }
        System.out.println(solution.toString());

        int[] couleurs = new int[n];
        for (int i = 0; i < n; i++) {
            couleurs[i] = solution.getIntVal(vars[i]);
        }
        return couleurs;
    }

    /**
     * Disposition classique du graphe de Petersen :
     * - pentagone extérieur : 0-1-4-5-3 ;
     * - étoile intérieure   : 2-6-8-9-7 ;
     * - rayons : 0-2, 1-8, 4-7, 5-6, 3-9 (chaque sommet intérieur est sous son voisin extérieur).
     */
    static double[][] positionsPentagoneEtoile() {
        double[][] pos = new double[10][];
        int[] exterieur = {0, 1, 4, 5, 3};
        int[] interieur = {2, 8, 7, 6, 9}; // interieur[k] est relié à exterieur[k]
        for (int k = 0; k < 5; k++) {
            double angle = -90 + 72 * k;   // sommet 0 en haut, sens horaire
            pos[exterieur[k]] = point(angle, 1.0);
            pos[interieur[k]] = point(angle, 0.5);
        }
        return pos;
    }

    private static double[] point(double angleDeg, double rayon) {
        double a = Math.toRadians(angleDeg);
        return new double[]{rayon * Math.cos(a), rayon * Math.sin(a)};
    }

    public static void main(String[] args) throws IOException {
        graphe g = new graphe(10); // sommets numérotés de 0 à 9
        g.ajouterArete(1, 4);
        g.ajouterArete(1, 0);
        g.ajouterArete(1, 8);
        g.ajouterArete(0, 2);
        g.ajouterArete(0, 3);
        g.ajouterArete(3, 5);
        g.ajouterArete(3, 9);
        g.ajouterArete(9, 8);
        g.ajouterArete(8, 6);
        g.ajouterArete(9, 7);
        g.ajouterArete(2, 6);
        g.ajouterArete(2, 7);
        g.ajouterArete(5, 6);
        g.ajouterArete(5, 4);
        g.ajouterArete(4, 7);

        int[] couleurs = new coloriage_de_graphe(g, 3).colorier();
        if (couleurs != null) {
            BufferedImage img = affichage_graphe.dessiner(g, couleurs, positionsPentagoneEtoile());
            affichage_graphe.enregistrer(img, "coloriage.png");
            affichage_graphe.afficher(img);
        }
    }
}
