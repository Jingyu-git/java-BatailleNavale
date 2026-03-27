package batailleNavale;
public abstract class JoueurAvecGrille extends Joueur {
   protected GrilleNavale grille;
   public JoueurAvecGrille(GrilleNavale g, String nom) {
       super(g.getTaille(), nom);
       this.grille = g;
   }
   public JoueurAvecGrille(GrilleNavale g) {
       this(g, "Joueur");
   }
   @Override
   public int defendre(Coordonnee c) {
       // 1. On enregistre le tir
       boolean touche = this.grille.recoitTir(c);
      
       if (touche) {
           // 2. PRIORITÉ 1 : Est-ce que TOUT est fini ?
           if (this.grille.perdu()) {
               return GAMEOVER;
           }
           // 3. PRIORITÉ 2 : Est-ce que ce bateau précis vient de couler ?
           if (this.grille.estCoule(c)) {
               return COULE;
           }
           // 4. Sinon, il est juste touché
           return TOUCHE;
       } else {
           return A_L_EAU;
       }
   }
}

