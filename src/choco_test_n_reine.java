

import org.chocosolver.solver.Model;
import org.chocosolver.solver.Solution;
import org.chocosolver.solver.variables.IntVar;

public class choco_test_n_reine {

    public static void main(String[] args) {
        int n = 8;
        Model mon_modele = new Model(n + "-queens problem");

        // vars[q] = ligne de la reine placée dans la colonne q
        IntVar[] vars = new IntVar[n];
        for (int q = 0; q < n; q++) {
            vars[q] = mon_modele.intVar("Q_" + q, 1, n);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                // pas deux reines sur la même ligne
                mon_modele.arithm(vars[i], "!=", vars[j]).post();
                // pas deux reines sur la même diagonale
                mon_modele.arithm(vars[i], "!=", vars[j], "-", j - i).post();
                mon_modele.arithm(vars[i], "!=", vars[j], "+", j - i).post();
            }
        }

        System.out.println(mon_modele.toString());

        Solution solution = mon_modele.getSolver().findSolution();
        if (solution != null) {
            System.out.println(solution.toString());
        } else {
            System.out.println("Aucune solution.");
        }
    }
}