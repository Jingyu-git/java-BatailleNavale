package batailleNavale;
/**
* Classe abstraite représentant un joueur (humain ou automatique).
* Elle définit la structure de base et le déroulement d'une partie.
*/
public abstract class Joueur {
   // Constantes représentant les états possibles après un tir
   public final static int TOUCHE = 1;
   public final static int COULE = 2;
   public final static int A_L_EAU = 3;
   public final static int GAMEOVER = 4;
    private Joueur adversaire;
   private int tailleGrille;
   private String nom;
   /**
    * Constructeur complet.
    * @param tailleGrille Taille de la grille.
    * @param nom Nom du joueur.
    */
   public Joueur(int tailleGrille, String nom) {
       this.tailleGrille = tailleGrille;
       this.nom = nom;
   }
   /**
    * Constructeur avec nom par défaut.
    */
   public Joueur(int tailleGrille) {
       this.tailleGrille = tailleGrille;
       this.nom = "Joueur";
   }
   public int getTailleGrille() {
       return this.tailleGrille;
   }
   public String getNom() {
       return this.nom;
   }
   /**
    * Initialise la partie entre ce joueur et un adversaire.
    * @param j L'adversaire avec qui jouer.
    */
   public void jouerAvec(Joueur j) {
       this.adversaire = j;
       j.adversaire = this;
       deroulementJeu(this, j);
   }
   /**
    * Gère la boucle principale du jeu : attaque, défense et alternance des tours.
    * @param attaquant Le joueur dont c'est le tour de tirer.
    * @param defenseur Le joueur qui subit l'attaque.
    */
   private static void deroulementJeu(Joueur attaquant, Joueur defenseur) {
       int res = 0;
      
       // La partie continue tant qu'un joueur n'a pas perdu (GAMEOVER)
       while (res != GAMEOVER) {
          
           // L'attaquant choisit une coordonnée
           Coordonnee c = attaquant.choixAttaque();
          
           // Le défenseur traite le tir et renvoie l'état (touché, coulé, etc.)
           res = defenseur.defendre(c);
          
           // Mise à jour des interfaces/données de chaque joueur selon le résultat
           attaquant.retourAttaque(c, res);
           defenseur.retourDefense(c, res);
          
           // Alternance des rôles : le défenseur devient l'attaquant
           Joueur x = attaquant;
           attaquant = defenseur;
           defenseur = x;
       }
   }
   // Méthodes de retour d'information pour mettre à jour l'affichage ou l'IA
   protected abstract void retourAttaque(Coordonnee c, int etat);
   protected abstract void retourDefense(Coordonnee c, int etat);
   /**
    * Demande au joueur de choisir une coordonnée pour son prochain tir.
    * @return La coordonnée choisie.
    */
   public abstract Coordonnee choixAttaque();
   /**
    * Gère la réception d'un tir adverse.
    * @param c La coordonnée visée par l'adversaire.
    * @return L'état résultant (TOUCHE, COULE, A_L_EAU, ou GAMEOVER).
    */
   public abstract int defendre(Coordonnee c);
}
