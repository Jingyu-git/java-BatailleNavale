package batailleNavale;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
/**
* Représente la fenêtre principale d'un joueur.
* Elle affiche côte à côte la grille pour attaquer et la grille pour se défendre.
*/
public class FenetreJoueur extends JFrame {
   private JPanel contentPane;
   private GrilleGraphique grilleTirs;
   private GrilleNavaleGraphique grilleDefense;
   /**
    * Constructeur par défaut créant une partie standard pour 10x10.
    */
   public FenetreJoueur() {
       this("Nom du joueur", 10);
   }
   /**
    * Constructeur principal de la fenêtre.
    * @param nom Le nom du joueur affiché dans le titre.
    * @param taille La dimension des grilles (nombre de cases).
    */
   public FenetreJoueur(String nom, int taille) {
       setTitle("Bataille Navale - " + nom);
      
       // DISPOSE_ON_CLOSE permet de fermer cette fenêtre sans arrêter tout le programme
       setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
       setPreferredSize(new Dimension(800, 400));
      
       // Organisation de la fenêtre en 1 ligne et 2 colonnes avec un espacement de 10 pixels
       // Cela crée l'effet de deux grilles côte à côte.
       contentPane = new JPanel(new GridLayout(1, 2, 10, 10));
       contentPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       setContentPane(contentPane);
      
       // Initialisation de la grille d'attaque (à gauche)
       grilleTirs = new GrilleGraphique(taille);
       grilleTirs.setBorder(BorderFactory.createTitledBorder("Grille de tirs"));
       contentPane.add(grilleTirs);
      
       // Initialisation de la grille de défense (à droite)
       grilleDefense = new GrilleNavaleGraphique(taille);
       grilleDefense.getGrilleGraphique().setBorder(BorderFactory.createTitledBorder("Grille de défense"));
       contentPane.add(grilleDefense.getGrilleGraphique());
      
       // Placement automatique des navires au démarrage
       // J'ai nettoyé la syntaxe du tableau
       int[] taillesNavires = {5, 4, 3, 3, 2};
       grilleDefense.placementAuto(taillesNavires);
      
       // Ajuste la taille de la fenêtre automatiquement et la centre sur l'écran
       pack();
       setLocationRelativeTo(null);
       setVisible(true);
   }
   /**
    * @return La grille sur laquelle le joueur clique pour attaquer.
    */
   public GrilleGraphique getGrilleTirs() {
       return grilleTirs;
   }
   /**
    * @return La grille contenant la flotte du joueur.
    */
   public GrilleNavaleGraphique getGrilleDefense() {
       return grilleDefense;
   }
}


