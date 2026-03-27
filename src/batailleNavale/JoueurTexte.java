package batailleNavale;
import java.util.Scanner;
/**
* Représente un joueur humain qui joue via la console (en mode texte).
* Cette classe utilise les entrées clavier pour les attaques et affiche les résultats à l'écran.
*/
public class JoueurTexte extends JoueurAvecGrille {
   private Scanner sc;
   /**
    * Constructeur initialisant le joueur avec une grille existante et un nom.
    * @param g La grille navale du joueur.
    * @param nom Le nom du joueur.
    */
   public JoueurTexte(GrilleNavale g, String nom) {
       super(g, nom);
       this.sc = new Scanner(System.in);
   }
   /**
    * Constructeur avec un nom par défaut ("Joueur").
    * @param g La grille navale du joueur.
    */
   public JoueurTexte(GrilleNavale g) {
       super(g);
       this.sc = new Scanner(System.in);
   }
   /**
    * Constructeur créant une nouvelle grille avec une flotte standard selon une taille donnée.
    * @param nom Le nom du joueur.
    * @param taille La dimension de la grille.
    */
   public JoueurTexte(String nom, int taille) {
       // Crée une grille
       super(new GrilleNavale(taille, new int[]{5, 5, 5, 4, 4, 4, 3, 3, 3, 2, 2, 2}), nom);
       this.sc = new Scanner(System.in);
      
       // IMPORTANT : On force le placement des navires car on l'a désactivé dans le constructeur de GrilleNavale
       int[] navires = {5, 5, 5, 4, 4, 4, 3, 3, 3, 2, 2, 2};
       this.grille.placementAuto(navires);
   }
   /**
    * Affiche le résultat d'une attaque effectuée par ce joueur sur l'adversaire.
    * @param c La coordonnée visée.
    * @param etat Le résultat du tir (TOUCHE, COULE, A_L_EAU, GAMEOVER).
    */
   @Override
   protected void retourAttaque(Coordonnee c, int etat) {
       switch (etat) {
           case TOUCHE:
               System.out.println("Le bateau a été touché en " + c);
               break;
           case COULE:
               System.out.println("Super! Le bateau de l'adversaire coule en " + c);
               break;
           case A_L_EAU:
               System.out.println("Oops, tir à l'eau en " + c);
               break;
           case GAMEOVER:
               System.out.println("Vous avez gagné!");
               break;
       }
   }
   /**
    * Affiche le résultat d'une attaque subie par ce joueur (défense).
    * @param c La coordonnée visée par l'adversaire.
    * @param etat Le résultat du tir subi.
    */
   @Override
   protected void retourDefense(Coordonnee c, int etat) {
       switch (etat) {
           case TOUCHE:
               System.out.println("Aie ! Votre bateau a été touché en " + c);
               break;
           case COULE:
               System.out.println("Catastrophe ! Votre bateau coule en " + c);
               break;
           case A_L_EAU:
               System.out.println("Ouf ! L'adversaire a tiré dans l'eau.");
               break;
           case GAMEOVER:
               System.out.println("L'adversaire a gagné...");
               break;
       }
   }
   /**
    * Demande à l'utilisateur de saisir une coordonnée au clavier pour attaquer.
    * @return Une nouvelle instance de Coordonnee basée sur la saisie (ex: "B3").
    */
   @Override
   public Coordonnee choixAttaque() {
       System.out.println("Entrez les coordonnées à attaquer (ex: A5): ");
       // Lit la saisie et la convertit en majuscules
       String input = sc.next().toUpperCase();
       // Utilise le constructeur de Coordonnee acceptant une String
       return new Coordonnee(input);
   }
}
