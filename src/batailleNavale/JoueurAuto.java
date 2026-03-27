package batailleNavale;
import java.util.*;
/*Joueur automatique intelligent pour la bataille navale.
* Utilise une stratégie de chasse avec patterns et priorités.*/
public class JoueurAuto extends JoueurAvecGrille {
  // Constantes pour les directions (0=Nord, 1=Est, 2=Sud, 3=Ouest)
  private final static int NORD = 0, EST = 1, SUD = 2, OUEST = 3;
   // Liste des coordonnées à éviter (tirs déjà tentés)
  private Coordonnee[] exclues;
  private int nbExclues;  // Nombre actuel d'exclues
   private int tailleGrille;           // Taille de la grille
  private int casesTouchees;          // Compteur de cases touchées en chasse
  private Coordonnee origine;         // Origine du bateau touché (début de chasse)
  private int direction;              // Direction actuelle de chasse (0-3)
  private Coordonnee prochainTir;     // Prochain tir calculé
  private PriorityQueue<Coordonnee> ciblesPrioritaires;  // Cibles prioritaires (voisins touchés)
  private Random random;              // Générateur aléatoire
  private boolean modeChasse;         // true = chasse un bateau touché
  private int patternOffset;          // Décalage pour pattern de tirs
  //Constructeur avec grille et nom
  public JoueurAuto(GrilleNavale g, String nom) {
      super(g, nom);
      initialiser(g);
  }
  //Constructeur avec grille seulement
  public JoueurAuto(GrilleNavale g) {
      super(g);
      initialiser(g);
  }
   //Constructeur complet : crée grille + flotte standard
  public JoueurAuto(String nom, int taille) {
      // Flotte standard : 3x5, 3x4, 3x3, 3x2
      super(new GrilleNavale(taille, new int[]{5, 4, 3, 3, 2}));
      initialiser(grille);
  }
  //Initialise l'état du joueur auto
  private void initialiser(GrilleNavale g) {
      exclues = new Coordonnee[20];           // Tableau extensible des exclues
      nbExclues = 0;
      tailleGrille = g.getTaille();
      ciblesPrioritaires = new PriorityQueue<>((a, b) ->
          Integer.compare(prioriteCible(a), prioriteCible(b)));  // File prioritaire
      random = new Random();
      modeChasse = false;
      patternOffset = random.nextInt(4);      // Pattern aléatoire au départ
      prochainTir = tirAleatoirePattern();    // Premier tir
      casesTouchees = 0;
      origine = null;
      direction = patternOffset;
  }
  //Calcule la priorité d'une cible (100 si voisin de touche, +aléatoire)
  private int prioriteCible(Coordonnee c) {
      int score = 0;
      if (estVoisinOrigine(c)) score += 100;  // Priorité max aux voisins
      score += random.nextInt(50);            // + aléatoire
      return score;
  }
  // Vérifie si coordonnée est voisine de l'origine touchée
  private boolean estVoisinOrigine(Coordonnee c) {
      if (origine == null) return false;
      // Test les 4 directions
      for (int d = 0; d < 4; d++) {
          Coordonnee voisin = voisineDirection(origine, d);
          if (voisin != null && voisin.equals(c)) return true;
      }
      return false;
  }
  //Tir aléatoire avec pattern (décalé pour éviter répétitions)
  private Coordonnee tirAleatoirePattern() {
      int tentatives = 0;
      while (tentatives < 100) {  // Max 100 tentatives
          // Pattern en spirale/décalé
          int ligne = (random.nextInt(tailleGrille) + patternOffset) % tailleGrille;
          int col = (random.nextInt(tailleGrille) + patternOffset * 2) % tailleGrille;
          Coordonnee c = new Coordonnee(ligne, col);
          if (!estExclue(c)) return c;
          tentatives++;
      }
      return aleatoireNonExclue();  // Fallback
  }
  //Tir totalement aléatoire (hors exclues)
  private Coordonnee aleatoireNonExclue() {
      int tentatives = 0;
      while (tentatives < 1000) {
          Coordonnee c = new Coordonnee(
              random.nextInt(tailleGrille),
              random.nextInt(tailleGrille)
          );
          if (!estExclue(c)) return c;
          tentatives++;
      }
      return new Coordonnee(0, 0);  // Urgence
  }
  // Vérifie si coordonnée déjà exclue (tir précédent)
  private boolean estExclue(Coordonnee c) {
      for (int i = 0; i < nbExclues; i++) {
          if (exclues[i] != null && exclues[i].equals(c)) return true;
      }
      return false;
  }
  // Ajoute coordonnée aux exclues (évite retirs)
  private void exclure(Coordonnee c) {
      // Redimensionne si plein
      if (nbExclues == exclues.length) {
          exclues = Arrays.copyOf(exclues, exclues.length + 10);
      }
      exclues[nbExclues++] = c;
      // Reset si trop plein (évite mémoire infinie)
      if (nbExclues > tailleGrille * tailleGrille / 2) nbExclues = 0;
  }
  // Utilitaires direction
  private void tourne() { direction = (direction + 1) % 4; }
  private void inverse() { tourne(); tourne(); }  // Uターン
  //Coordonnée voisine dans une direction
   private Coordonnee voisineDirection(Coordonnee c, int dir) {
      try {
          switch (dir) {
              case NORD:  return new Coordonnee(c.getLigne()-1, c.getColonne());
              case EST:   return new Coordonnee(c.getLigne(), c.getColonne()+1);
              case SUD:   return new Coordonnee(c.getLigne()+1, c.getColonne());
              case OUEST: return new Coordonnee(c.getLigne(), c.getColonne()-1);
          }
      } catch (IllegalArgumentException e) {
          return null;  // Hors grille
      }
      return null;
  }
  //Vérifie si coordonnée valide (grille + non exclue)
  private boolean valide(Coordonnee c) {
      if (c == null) return false;
      return c.getLigne() >= 0 && c.getLigne() < tailleGrille &&
             c.getColonne() >= 0 && c.getColonne() < tailleGrille &&
             !estExclue(c);
  }
  //CHOIX PRINCIPAL : décide du prochain tir
  @Override
  public Coordonnee choixAttaque() {
      Coordonnee cible = null;
      // 80% chance de prendre cible prioritaire si dispo
      if (!ciblesPrioritaires.isEmpty() && random.nextDouble() < 0.8) {
          cible = ciblesPrioritaires.poll();
          if (valide(cible)) {
              exclure(cible);
              return cible;
          }
      }
      // Mode chasse => suit bateau touché
      if (modeChasse && valide(prochainTir)) {
          cible = prochainTir;
      } else {
          cible = tirAleatoirePattern();
      }
      exclure(cible);
      return cible;
  }
  // Réaction au résultat d'un tir ennemi
   @Override
  protected void retourAttaque(Coordonnee c, int etat) {
      switch (etat) {
          case Joueur.TOUCHE:
              // Premier touche => commence chasse
              if (casesTouchees == 0) {
                  origine = c;
                  modeChasse = true;
              }
              casesTouchees++;
            
              // Cherche direction valide
              prochainTir = voisineDirection(c, direction);
              if (!valide(prochainTir)) {
                  inverse();
                  prochainTir = voisineDirection(origine, direction);
              }
            
              // Ajoute TOUS les voisins valides en prioritaire
              for (int d = 0; d < 4; d++) {
                  Coordonnee voisin = voisineDirection(c, d);
                  if (valide(voisin)) ciblesPrioritaires.offer(voisin);
              }
              break;
          case Joueur.A_L_EAU:
              // Un seul toucher = tourne jusqu'à valide
              if (casesTouchees == 1) {
                  do {
                      tourne();
                      prochainTir = voisineDirection(origine, direction);
                  } while (!valide(prochainTir));
              }
              // Plusieurs touchers => inverse direction
              else if (casesTouchees > 1) {
                  inverse();
                  prochainTir = voisineDirection(origine, direction);
              }
              // Aucun => aléatoire + fin chasse
              else {
                  prochainTir = tirAleatoirePattern();
                  modeChasse = false;
              }
              break;
          case Joueur.COULE:
              // Bateau coulé => reset complet
              casesTouchees = 0;
              origine = null;
              modeChasse = false;
              ciblesPrioritaires.clear();
              prochainTir = tirAleatoirePattern();
              break;
      }
      // 10% chance de reset pattern (évite blocages)
      if (random.nextDouble() < 0.1) prochainTir = tirAleatoirePattern();
  }
  //Réaction à un tir reçu (vide pour la machine)
  @Override
  protected void retourDefense(Coordonnee c, int etat) {
      // La machine ne réagit pas à sa défense (pas d'affichage), c'est une methode abstraite
  }
}

