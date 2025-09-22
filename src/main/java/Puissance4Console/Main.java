package Puissance4Console;
public class Main {
    public static void main(String[] args) {
        try {
            Joueur j1 = new Joueur("Joueur 1", 'X');
            Joueur j2 = new Joueur("Joueur 2", 'O');
            Jeu jeu = new Jeu(j1, j2);
            jeu.demarrer();
        } catch (Exception e) {
            System.out.println("❌ Une erreur est survenue : " + e);
            e.printStackTrace(); // affiche la vraie erreur avec les lignes
        }
    }
}
