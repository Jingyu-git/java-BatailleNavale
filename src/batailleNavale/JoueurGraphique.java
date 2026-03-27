package batailleNavale;
import java.awt.Color;
import javax.swing.JOptionPane;
/**
* Représente un joueur humain utilisant une interface graphique.
* Cette classe fait le lien entre les actions de l'utilisateur sur la grille et la logique du jeu.
*/
public class JoueurGraphique extends JoueurAvecGrille {
   /** Grille sur laquelle le joueur clique pour effectuer ses tirs */
   private GrilleGraphique grilleTirs;
   /**
    * Constructeur complet pour un joueur graphique.
    * @param grilleDefense La grille contenant les navires du joueur.
    * @param grilleTirs La grille permettant de viser l'adversaire.
    * @param nom Le nom du joueur.
    */
   public JoueurGraphique(GrilleNavaleGraphique grilleDefense, GrilleGraphique grilleTirs, String nom) {
       super(grilleDefense, nom);
       this.grilleTirs = grilleTirs;
   }
   /**
    * Constructeur avec un nom par défaut ("Joueur").
    */
   public JoueurGraphique(GrilleNavaleGraphique grilleDefense, GrilleGraphique grilleTirs) {
       this(grilleDefense, grilleTirs, "Joueur");
   }
   /**
    * Récupère la coordonnée choisie par l'utilisateur suite à un clic sur la grille d'attaque.
    * @return La Coordonnee sélectionnée graphiquement.
    */
   @Override
   public Coordonnee choixAttaque() {
       return grilleTirs.getCoordonneeSelectionnee();
   }
   /**
    * Gère l'affichage des informations lorsque l'adversaire touche ou coule un navire du joueur.
    * @param c La coordonnée visée par l'adversaire.
    * @param etat L'état du tir (TOUCHE, COULE, GAMEOVER).
    */
   @Override
   protected void retourDefense(Coordonnee c, int etat) {
       switch (etat) {
           case TOUCHE:
               JOptionPane.showMessageDialog(grilleTirs, "Votre navire a été touché en " + c);
               break;
           case COULE:
               JOptionPane.showMessageDialog(grilleTirs, "Votre navire a été coulé en " + c);
               break;
           case GAMEOVER:
               JOptionPane.showMessageDialog(grilleTirs, "Vous avez perdu !");
               break;
       }
   }
   /**
    * Met à jour graphiquement la grille d'attaque après un tir et affiche le résultat.
    * @param c La coordonnée visée.
    * @param etat Le résultat (A_L_EAU : bleu, TOUCHE/COULE : rouge).
    */
   @Override
   protected void retourAttaque(Coordonnee c, int etat) {
       switch (etat) {
           case TOUCHE:
               grilleTirs.colorie(c, Color.RED);
               break;
           case COULE:
               grilleTirs.colorie(c, Color.RED);
               JOptionPane.showMessageDialog(grilleTirs, "Vous avez coulé un navire en " + c + " !");
               break;
           case A_L_EAU:
               grilleTirs.colorie(c, Color.BLUE);
               break;
           case GAMEOVER:
               grilleTirs.colorie(c, Color.RED);
               JOptionPane.showMessageDialog(grilleTirs, "Vous avez gagné !");
               break;
       }
   }
}
