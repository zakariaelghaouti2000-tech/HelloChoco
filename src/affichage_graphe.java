import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

/**
 * Dessine un graphe colorié : sommets placés sur un cercle,
 * chaque sommet rempli avec la couleur trouvée par le solveur.
 */
public class affichage_graphe {

    // palette : couleur 1 -> PALETTE[0], couleur 2 -> PALETTE[1], ...
    private static final Color[] PALETTE = {
        new Color(230, 57, 70),   // rouge
        new Color(42, 157, 143),  // vert
        new Color(69, 123, 157),  // bleu
        new Color(244, 162, 97),  // orange
        new Color(131, 56, 236),  // violet
        new Color(233, 196, 106), // jaune
        new Color(120, 120, 120), // gris
    };

    private static final int TAILLE = 600;  // taille de l'image en pixels
    private static final int RAYON_SOMMET = 22;

    /** Dessine avec les sommets répartis sur un cercle. */
    public static BufferedImage dessiner(graphe g, int[] couleurs) {
        int n = g.getN();
        double[][] pos = new double[n][2];
        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n - Math.PI / 2;
            pos[i][0] = Math.cos(angle);
            pos[i][1] = Math.sin(angle);
        }
        return dessiner(g, couleurs, pos);
    }

    /**
     * Construit l'image du graphe colorié. couleurs[i] est la couleur (1..m) du sommet i.
     * pos[i] = {x, y} est la position du sommet i, avec x et y entre -1 et 1
     * (0,0 = centre de l'image, y vers le bas).
     */
    public static BufferedImage dessiner(graphe g, int[] couleurs, double[][] pos) {
        int n = g.getN();
        BufferedImage img = new BufferedImage(TAILLE, TAILLE, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // fond blanc
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, TAILLE, TAILLE);

        // conversion des positions (-1..1) en pixels
        int[] px = new int[n];
        int[] py = new int[n];
        int cx = TAILLE / 2, cy = TAILLE / 2;
        int r = TAILLE / 2 - 70;
        for (int i = 0; i < n; i++) {
            px[i] = (int) Math.round(cx + r * pos[i][0]);
            py[i] = (int) Math.round(cy + r * pos[i][1]);
        }

        // arêtes
        g2.setColor(new Color(60, 60, 60));
        g2.setStroke(new BasicStroke(2f));
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (g.sontVoisins(i, j)) {
                    g2.drawLine(px[i], py[i], px[j], py[j]);
                }
            }
        }

        // sommets
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        FontMetrics fm = g2.getFontMetrics();
        for (int i = 0; i < n; i++) {
            g2.setColor(PALETTE[(couleurs[i] - 1) % PALETTE.length]);
            g2.fillOval(px[i] - RAYON_SOMMET, py[i] - RAYON_SOMMET, 2 * RAYON_SOMMET, 2 * RAYON_SOMMET);
            g2.setColor(Color.BLACK);
            g2.drawOval(px[i] - RAYON_SOMMET, py[i] - RAYON_SOMMET, 2 * RAYON_SOMMET, 2 * RAYON_SOMMET);

            String label = String.valueOf(i);
            g2.setColor(Color.WHITE);
            g2.drawString(label, px[i] - fm.stringWidth(label) / 2, py[i] + fm.getAscent() / 2 - 2);
        }

        // titre
        g2.setColor(Color.BLACK);
        g2.drawString("Coloriage du graphe (" + n + " sommets)", 15, 25);
        g2.dispose();
        return img;
    }

    /** Enregistre l'image en PNG. */
    public static void enregistrer(BufferedImage img, String fichier) throws IOException {
        File f = new File(fichier);
        ImageIO.write(img, "png", f);
        System.out.println("Image enregistrée : " + f.getAbsolutePath());
    }

    /** Ouvre une fenêtre qui affiche l'image (ignoré s'il n'y a pas d'écran). */
    public static void afficher(BufferedImage img) {
        if (GraphicsEnvironment.isHeadless()) {
            return;
        }
        JFrame fenetre = new JFrame("Coloriage de graphe");
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.add(new JLabel(new ImageIcon(img)));
        fenetre.pack();
        fenetre.setLocationRelativeTo(null);
        fenetre.setVisible(true);
    }
}
