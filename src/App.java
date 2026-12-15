import org.chocosolver.solver.Model;
import org.chocosolver.solver.variables.IntVar;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World - Choco Solver!");

        Model model = new Model("Hello Choco");
        IntVar x = model.intVar("x", 1, 10);

        model.arithm(x, ">", 5).post();

        if (model.getSolver().solve()) {
            System.out.println("Solution trouvee : x = " + x.getValue());
        } else {
            System.out.println("Aucune solution trouvee.");
        }
    }
}
