package batailleNavale;
/**
* Représente une coordonnée (ligne, colonne) sur la grille de jeu.
*/
public class Coordonnee implements Comparable<Coordonnee> {
  
   /** Taille maximale de la grille (A-Z) */
   public static final int MAX = 26;
   private int ligne;
   private int colonne;
   /** * Constructeur à partir d'indices numériques (0 à 25).
    */
   public Coordonnee(int ligne, int colonne) {
       if (ligne < 0 || ligne >= MAX || colonne < 0 || colonne >= MAX) {
           throw new IllegalArgumentException("Coordonnée hors grille (A-Z, 1-26)");
       }
       this.ligne = ligne;
       this.colonne = colonne;
   }
   /** * Constructeur à partir d'une chaîne (ex: "A1", "B10").
    */
   public Coordonnee(String s) {
       if (s == null || s.length() < 2 || s.length() > 3) {
           throw new IllegalArgumentException("Format invalide");
       }
      
       // Conversion de la lettre en indice de colonne (A=0, B=1...)
       char colChar = Character.toUpperCase(s.charAt(0));
       int col = colChar - 'A';
      
       // Conversion du chiffre en indice de ligne (1=0, 2=1...)
       int lig = Integer.parseInt(s.substring(1)) - 1;
       if (col < 0 || col >= MAX || lig < 0 || lig >= MAX) {
           throw new IllegalArgumentException("Coordonnée hors grille");
       }
       this.colonne = col;
       this.ligne = lig;
   }
   /** * Retourne la coordonnée au format lisible (ex: "A1").
    */
   @Override // vérification de sécurité au moment de la compilation
   public String toString() {
       return "" + (char) (this.colonne + 'A') + (this.ligne + 1);
   }
   public int getLigne() {
       return this.ligne;
   }
   public int getColonne() {
       return this.colonne;
   }
   /** * Compare si deux objets Coordonnee ont les mêmes valeurs.
    */
   @Override // vérification de sécurité au moment de la compilation
   public boolean equals(Object obj) {
       if (this == obj) {
           return true;
       }
       if (obj == null || !(obj instanceof Coordonnee)) {
           return false;
       }
       Coordonnee other = (Coordonnee) obj;
       return this.ligne == other.ligne && this.colonne == other.colonne;
   }
   /** * Génère un code de hachage unique pour le stockage en collection (HashMap/HashSet).
    */
   @Override // vérification de sécurité au moment de la compilation
   public int hashCode() {
       /* Les premiers nombres offrent une meilleure distribution du hachage et
          réduisent les collisions dans les collections basées sur le hachage (HashMap, HashSet, etc.)
          Optimisation JVM - 31 peut être optimisé par le compilateur comme `(i << 5) - i`
          (décalage à gauche de 5 bits moins i), ce qui le rend très rapide */
       return 31 * ligne + colonne;
   }
   /** * Vérifie si la coordonnée 'c' est adjacente (haut, bas, gauche, droite).
    */
   public boolean voisine(Coordonnee c) {
       return Math.abs(ligne - c.ligne) + Math.abs(colonne - c.colonne) == 1;
   }
   /** * Définit l'ordre de tri : par ligne d'abord, puis par colonne.
    */
   @Override // vérification de sécurité au moment de la compilation
   public int compareTo(Coordonnee c) {
       if (ligne != c.ligne) {
           return Integer.compare(ligne, c.ligne);
       } else {
           return Integer.compare(colonne, c.colonne);
       }
   }
}
