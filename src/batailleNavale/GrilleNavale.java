package batailleNavale;
/**
* Représente la grille de jeu d'un joueur contenant ses navires et les tirs reçus.
*/
public class GrilleNavale {
   private Navire[] navires;
   private int nbNavires;
   private int taille;
   private Coordonnee[] tirsRecus;
   private int nbTirsRecus;
   /**
    * Constructeur avec placement automatique des navires.
    * @param taille Dimension de la grille.
    * @param taillesNavires Tableau contenant la longueur de chaque navire à placer.
    */
   public GrilleNavale(int taille, int[] taillesNavires) {
       if (taille < 1 || taille > 26) {
           throw new IllegalArgumentException("Taille max = 26");
       }
     
       this.taille = taille;
       this.navires = new Navire[taillesNavires.length];
       this.nbNavires = 0;
       this.tirsRecus = new Coordonnee[taille * taille];
       this.nbTirsRecus = 0;
     
       // IMPORTANT : J'ai commenté cette ligne pour éviter que les bateaux soient placés 2 fois.
       // C'est FenetreJoueur ou BatailleNavale qui s'en chargeront.
       // placementAuto(taillesNavires);
   }
   /**
    * Constructeur pour une grille vide.
    */
   public GrilleNavale(int taille, int nbNavires) {
       if (taille < 1 || taille > 26) {
           throw new IllegalArgumentException("Taille max = 26");
       }
     
       this.taille = taille;
       this.navires = new Navire[nbNavires];
       this.nbNavires = 0;
       this.tirsRecus = new Coordonnee[taille * taille];
       this.nbTirsRecus = 0;
   }
   /**
    * Affiche la grille en format texte (A-Z pour les colonnes, 1-N pour les lignes).
    * Symboles : '.' vide, '#' navire, 'X' navire touché, 'O' tir à l'eau.
    */
   @Override
   public String toString() {
       StringBuilder sb = new StringBuilder();
       sb.append("   ");
       for (int j = 0; j < taille; j++) {
           sb.append(" ").append((char)('A' + j));
       }
       sb.append("\n");
       for (int i = 0; i < taille; i++) {
           sb.append(String.format("%2d ", i + 1));
           for (int j = 0; j < taille; j++) {
               Coordonnee c = new Coordonnee(i, j);
               char symbol = '.';
              
               // Vérification des navires
               for (int n = 0; n < nbNavires; n++) {
                   if (navires[n].estTouche(c)) {
                       symbol = 'X';
                   } else if (navires[n].contient(c)) {
                       symbol = '#';
                   }
               }
              
               // Vérification des tirs à l'eau
               if (symbol == '.' && estDansTirsRecus(c)) {
                   symbol = 'O';
               }
               sb.append(" ").append(symbol);
           }
           sb.append("\n");
       }
       return sb.toString();
   }
   public int getTaille() {
       return this.taille;
   }
   /**
    * Ajoute un navire à la grille.
    */
   public boolean ajouteNavire(Navire n) {
       // SÉCURITÉ : Si le tableau est plein, on refuse l'ajout (évite le crash)
       if (nbNavires >= navires.length) {
           return false;
       }
       if (!estDansGrille(n.getDebut()) || !estDansGrille(n.getFin())) {
           return false;
       }
     
       for (int i = 0; i < nbNavires; i++) {
           if (navires[i].touche(n) || navires[i].chevauche(n)) {
               return false;
           }
       }
     
       navires[nbNavires] = n;
       nbNavires++;
       return true;
   }
   /**
    * Place aléatoirement les navires sur la grille.
    */
   public void placementAuto(int[] taillesNavires) {
       for (int k = 0; k < taillesNavires.length; k++) {
           int longueur = taillesNavires[k];
           boolean place = false;
           int tentatives = 0;
          
           while (!place && tentatives < 1000) {
               tentatives++;
               boolean vertical = Math.random() < 0.5;
               int ligne;
               int colonne;
             
               if (vertical) {
                   ligne = (int)(Math.random() * (taille - longueur + 1));
                   colonne = (int)(Math.random() * taille);
               } else {
                   ligne = (int)(Math.random() * taille);
                   colonne = (int)(Math.random() * (taille - longueur + 1));
               }
             
               Coordonnee debut = new Coordonnee(ligne, colonne);
               Navire n = new Navire(debut, longueur, vertical);
               place = ajouteNavire(n);
           }
       }
   }
   private boolean estDansGrille(Coordonnee c) {
       return c.getLigne() >= 0 && c.getLigne() < this.taille &&
              c.getColonne() >= 0 && c.getColonne() < this.taille;
   }
   private boolean estDansTirsRecus(Coordonnee c) {
       for (int i = 0; i < this.nbTirsRecus; i++) {
           if (this.tirsRecus[i].equals(c)) {
               return true;
           }
       }
       return false;
   }
   private boolean ajouteDansTirsRecus(Coordonnee c) {
       if (this.estDansTirsRecus(c)) {
           return false;
       }
       this.tirsRecus[this.nbTirsRecus] = c;
       this.nbTirsRecus++;
       return true;
   }
   public boolean recoitTir(Coordonnee c) {
       if (!this.ajouteDansTirsRecus(c)) {
           return false;
       }
     
       boolean navireTouche = false;
       for (int i = 0; i < this.nbNavires; i++) {
           if (this.navires[i].recoitTir(c)) {
               navireTouche = true;
           }
       }
       return navireTouche;
   }
   public boolean perdu() {
       for (int i = 0; i < nbNavires; i++) {
           if (!navires[i].estCoule()) {
               return false;
           }
       }
       return true;
   }
   public boolean estCoule(Coordonnee c) {
       for (int i = 0; i < nbNavires; i++) {
           if (navires[i].contient(c) && navires[i].estCoule()) {
               return true;
           }
       }
       return false;
   }
   public boolean estTouche(Coordonnee c) {
       for (int i = 0; i < nbNavires; i++) {
           if (navires[i].estTouche(c)) {
               return true;
           }
       }
       return false;
   }
   public boolean estALEau(Coordonnee c) {
       return estDansTirsRecus(c) && !estTouche(c);
   }
}

