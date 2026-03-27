package batailleNavale;
import java.awt.Color;
/**
* Cette classe étend GrilleNavale pour y ajouter une représentation graphique.
* Elle permet de visualiser l'état de la grille de défense d'un joueur.
*/
public class GrilleNavaleGraphique extends GrilleNavale {
   /** Le composant visuel associé à cette grille */
   private GrilleGraphique grille;
   /**
    * Constructeur pour une grille navale graphique.
    * @param taille La dimension de la grille (carrée).
    */
   public GrilleNavaleGraphique(int taille) {
       // Initialise la logique parente avec 12 navires maximum
       super(taille, 12);
      
       // Initialise l'interface graphique correspondante
       this.grille = new GrilleGraphique(taille);
   }
   /**
    * Accesseur pour récupérer l'objet graphique.
    * @return L'instance de GrilleGraphique.
    */
   public GrilleGraphique getGrilleGraphique() {
       return grille;
   }
   /**
    * Spécialisation de l'ajout de navire pour inclure le coloriage.
    * @param n Le navire à ajouter.
    * @return true si le navire a été ajouté avec succès, false sinon.
    */
   @Override
   public boolean ajouteNavire(Navire n) {
       // Tente l'ajout logique du navire
       boolean ok = super.ajouteNavire(n);
      
       // Si l'ajout réussit, colorie le navire en VERT sur l'interface
       if (ok) {
           Coordonnee debut = n.getDebut();
           Coordonnee fin = n.getFin();
           grille.colorie(debut, fin, Color.GREEN);
       }
       return ok;
   }
   /**
    * Spécialisation de la réception d'un tir pour mettre à jour l'interface.
    * @param c La coordonnée visée par l'adversaire.
    * @return true si un navire est touché, false sinon.
    */
   @Override
   public boolean recoitTir(Coordonnee c) {
       // Traite le tir au niveau logique
       boolean touche = super.recoitTir(c);
      
       if (touche) {
           // Si touché, la case devient ROUGE
           grille.colorie(c, Color.RED);
       } else {
           // Si le tir tombe à l'eau, la case devient BLEUE
           if (estALEau(c)) {
               grille.colorie(c, Color.BLUE);
           }
       }
       return touche;
   }
}

