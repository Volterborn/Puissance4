package Puissance4Console;
import java.util.Scanner;

public class Jeu {
    private Plateau plateau;
    private Joueur joueur1;
    private Joueur joueur2;
    private Scanner scanner;

    public Jeu(Joueur j1, Joueur j2) {
        this.plateau = new Plateau();
        this.joueur1 = j1;
        this.joueur2 = j2;
        this.scanner = new Scanner(System.in);
    }

    public void demarrer() {
        Joueur actuel = joueur1;
        boolean fini = false;

        plateau.print();

        while (!fini) {
            System.out.println(actuel.getName() + " (" + actuel.getSymbol() + "), choisis une colonne (1-" + Plateau.COLS + "):");
            int col = lireColonne() - 1;

            if (col < 0 || col >= Plateau.COLS) {
                System.out.println("❌ Colonne invalide !");
                continue;
            }

            if (plateau.colonnePleine(col)) {
                System.out.println("⚠️ Colonne pleine, choisis-en une autre.");
                continue;
            }

            int ligne = plateau.jeton(col, actuel.getSymbol());
            if (ligne == -1) {
                System.out.println("❌ Erreur interne : impossible de poser le jeton.");
                continue;
            }

            plateau.print();

            if (plateau.victoire(ligne, col, actuel.getSymbol())) {
                System.out.println("🎉 " + actuel.getName() + " a gagné !");
                fini = true;
            } else if (plateau.estPleine()) {
                System.out.println("🤝 Match nul ! Le plateau est plein.");
                fini = true;
            } else {
                actuel = (actuel == joueur1) ? joueur2 : joueur1;
            }
        }
    }

    private int lireColonne() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                int col = Integer.parseInt(line);
                if (col >= 1 && col <= Plateau.COLS) {
                    return col;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Entrée invalide. Tape un nombre entre 1 et " + Plateau.COLS + " :");
        }
    }
}
