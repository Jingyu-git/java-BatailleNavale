package batailleNavale;
import java.awt.EventQueue;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.TitledBorder;
public class BatailleNavale {
   private JFrame frame;
   private JTextField tfTaille;
   private JTextField tfNomJoueur1;
   private JTextField tfNomJoueur2;
   private JRadioButton j1Graphique, j1Texte, j1Auto;
   private JRadioButton j2Graphique, j2Texte, j2Auto;
   private Joueur joueur1, joueur2;
   public static void main(String[] args) {
       EventQueue.invokeLater(() -> {
           try {
               BatailleNavale window = new BatailleNavale();
               window.frame.setVisible(true);
           } catch (Exception e) {
               e.printStackTrace();
           }
       });
   }
   public BatailleNavale() {
       initialize();
   }
   private void initialize() {
       // CORRECTION VISUELLE : Titre clair et taille adaptée
       frame = new JFrame("Bataille Navale - Menu");
       frame.setBounds(100, 100, 500, 480);
       frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       frame.setLocationRelativeTo(null);
      
       // --- TON DESIGN (GridBagLayout) CONSERVÉ INTACT ---
       GridBagLayout gridBagLayout = new GridBagLayout();
       gridBagLayout.columnWidths = new int[]{0, 0, 0};
       gridBagLayout.rowHeights = new int[]{0, 0, 0, 0, 0};
       gridBagLayout.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
       gridBagLayout.rowWeights = new double[]{0.0, 1.0, 1.0, 0.0, Double.MIN_VALUE};
       frame.getContentPane().setLayout(gridBagLayout);
       // --- ROW 0: Taille ---
       JLabel lblTaille = new JLabel("Taille de grille :");
       GridBagConstraints gbc_lblTaille = new GridBagConstraints();
       gbc_lblTaille.insets = new Insets(10, 10, 5, 5);
       gbc_lblTaille.anchor = GridBagConstraints.WEST;
       gbc_lblTaille.gridx = 0;
       gbc_lblTaille.gridy = 0;
       frame.getContentPane().add(lblTaille, gbc_lblTaille);
       tfTaille = new JTextField();
       tfTaille.setText("10");
       GridBagConstraints gbc_tfTaille = new GridBagConstraints();
       gbc_tfTaille.insets = new Insets(10, 0, 5, 10);
       gbc_tfTaille.fill = GridBagConstraints.HORIZONTAL;
       gbc_tfTaille.gridx = 1;
       gbc_tfTaille.gridy = 0;
       frame.getContentPane().add(tfTaille, gbc_tfTaille);
       tfTaille.setColumns(10);
       // --- ROW 1: JOUEUR 1 ---
       JPanel panelJoueur1 = new JPanel();
       panelJoueur1.setBorder(new TitledBorder(null, "Joueur 1", TitledBorder.LEADING, TitledBorder.TOP, null, null));
       GridBagConstraints gbc_panelJoueur1 = new GridBagConstraints();
       gbc_panelJoueur1.insets = new Insets(0, 10, 5, 10);
       gbc_panelJoueur1.fill = GridBagConstraints.BOTH;
       gbc_panelJoueur1.gridwidth = 2;
       gbc_panelJoueur1.gridx = 0;
       gbc_panelJoueur1.gridy = 1;
       frame.getContentPane().add(panelJoueur1, gbc_panelJoueur1);
       GridBagLayout gbl_panelJoueur1 = new GridBagLayout();
       gbl_panelJoueur1.columnWidths = new int[]{0, 0, 0};
       gbl_panelJoueur1.rowHeights = new int[]{0, 0, 0, 0, 0};
       gbl_panelJoueur1.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
       gbl_panelJoueur1.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
       panelJoueur1.setLayout(gbl_panelJoueur1);
       JLabel lblNom1 = new JLabel("Nom :");
       GridBagConstraints gbc_lblNom1 = new GridBagConstraints();
       gbc_lblNom1.insets = new Insets(0, 0, 5, 5);
       gbc_lblNom1.anchor = GridBagConstraints.EAST;
       gbc_lblNom1.gridx = 0;
       gbc_lblNom1.gridy = 0;
       panelJoueur1.add(lblNom1, gbc_lblNom1);
       tfNomJoueur1 = new JTextField();
       tfNomJoueur1.setText("Joueur 1");
       GridBagConstraints gbc_tfNomJoueur1 = new GridBagConstraints();
       gbc_tfNomJoueur1.insets = new Insets(0, 0, 5, 0);
       gbc_tfNomJoueur1.fill = GridBagConstraints.HORIZONTAL;
       gbc_tfNomJoueur1.gridx = 1;
       gbc_tfNomJoueur1.gridy = 0;
       panelJoueur1.add(tfNomJoueur1, gbc_tfNomJoueur1);
       tfNomJoueur1.setColumns(10);
       j1Graphique = new JRadioButton("Joueur graphique");
       j1Graphique.setSelected(true);
       GridBagConstraints gbc_j1Graphique = new GridBagConstraints();
       gbc_j1Graphique.anchor = GridBagConstraints.WEST;
       gbc_j1Graphique.insets = new Insets(0, 0, 5, 0);
       gbc_j1Graphique.gridwidth = 2;
       gbc_j1Graphique.gridx = 0;
       gbc_j1Graphique.gridy = 1;
       panelJoueur1.add(j1Graphique, gbc_j1Graphique);
       j1Texte = new JRadioButton("Joueur Texte");
       GridBagConstraints gbc_j1Texte = new GridBagConstraints();
       gbc_j1Texte.anchor = GridBagConstraints.WEST;
       gbc_j1Texte.insets = new Insets(0, 0, 5, 0);
       gbc_j1Texte.gridwidth = 2;
       gbc_j1Texte.gridx = 0;
       gbc_j1Texte.gridy = 2;
       panelJoueur1.add(j1Texte, gbc_j1Texte);
       j1Auto = new JRadioButton("Joueur Auto");
       GridBagConstraints gbc_j1Auto = new GridBagConstraints();
       gbc_j1Auto.anchor = GridBagConstraints.WEST;
       gbc_j1Auto.gridwidth = 2;
       gbc_j1Auto.gridx = 0;
       gbc_j1Auto.gridy = 3;
       panelJoueur1.add(j1Auto, gbc_j1Auto);
       ButtonGroup group1 = new ButtonGroup();
       group1.add(j1Graphique);
       group1.add(j1Texte);
       group1.add(j1Auto);
       // --- ROW 2: JOUEUR 2 ---
       JPanel panelJoueur2 = new JPanel();
       panelJoueur2.setBorder(new TitledBorder(null, "Joueur 2", TitledBorder.LEADING, TitledBorder.TOP, null, null));
       GridBagConstraints gbc_panelJoueur2 = new GridBagConstraints();
       gbc_panelJoueur2.insets = new Insets(0, 10, 5, 10);
       gbc_panelJoueur2.fill = GridBagConstraints.BOTH;
       gbc_panelJoueur2.gridwidth = 2;
       gbc_panelJoueur2.gridx = 0;
       gbc_panelJoueur2.gridy = 2;
       frame.getContentPane().add(panelJoueur2, gbc_panelJoueur2);
       GridBagLayout gbl_panelJoueur2 = new GridBagLayout();
       gbl_panelJoueur2.columnWidths = new int[]{0, 0, 0};
       gbl_panelJoueur2.rowHeights = new int[]{0, 0, 0, 0, 0};
       gbl_panelJoueur2.columnWeights = new double[]{0.0, 1.0, Double.MIN_VALUE};
       gbl_panelJoueur2.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE};
       panelJoueur2.setLayout(gbl_panelJoueur2);
       JLabel lblNom2 = new JLabel("Nom :");
       GridBagConstraints gbc_lblNom2 = new GridBagConstraints();
       gbc_lblNom2.insets = new Insets(0, 0, 5, 5);
       gbc_lblNom2.anchor = GridBagConstraints.EAST;
       gbc_lblNom2.gridx = 0;
       gbc_lblNom2.gridy = 0;
       panelJoueur2.add(lblNom2, gbc_lblNom2);
       tfNomJoueur2 = new JTextField();
       tfNomJoueur2.setText("Joueur 2");
       GridBagConstraints gbc_tfNomJoueur2 = new GridBagConstraints();
       gbc_tfNomJoueur2.insets = new Insets(0, 0, 5, 0);
       gbc_tfNomJoueur2.fill = GridBagConstraints.HORIZONTAL;
       gbc_tfNomJoueur2.gridx = 1;
       gbc_tfNomJoueur2.gridy = 0;
       panelJoueur2.add(tfNomJoueur2, gbc_tfNomJoueur2);
       tfNomJoueur2.setColumns(10);
       j2Graphique = new JRadioButton("Joueur graphique");
       j2Graphique.setSelected(true);
       GridBagConstraints gbc_j2Graphique = new GridBagConstraints();
       gbc_j2Graphique.anchor = GridBagConstraints.WEST;
       gbc_j2Graphique.insets = new Insets(0, 0, 5, 0);
       gbc_j2Graphique.gridwidth = 2;
       gbc_j2Graphique.gridx = 0;
       gbc_j2Graphique.gridy = 1;
       panelJoueur2.add(j2Graphique, gbc_j2Graphique);
       j2Texte = new JRadioButton("Joueur Texte");
       GridBagConstraints gbc_j2Texte = new GridBagConstraints();
       gbc_j2Texte.anchor = GridBagConstraints.WEST;
       gbc_j2Texte.insets = new Insets(0, 0, 5, 0);
       gbc_j2Texte.gridwidth = 2;
       gbc_j2Texte.gridx = 0;
       gbc_j2Texte.gridy = 2;
       panelJoueur2.add(j2Texte, gbc_j2Texte);
       j2Auto = new JRadioButton("Joueur Auto");
       GridBagConstraints gbc_j2Auto = new GridBagConstraints();
       gbc_j2Auto.anchor = GridBagConstraints.WEST;
       gbc_j2Auto.gridwidth = 2;
       gbc_j2Auto.gridx = 0;
       gbc_j2Auto.gridy = 3;
       panelJoueur2.add(j2Auto, gbc_j2Auto);
       ButtonGroup group2 = new ButtonGroup();
       group2.add(j2Graphique);
       group2.add(j2Texte);
       group2.add(j2Auto);
       // --- ROW 3: BOUTON LANCER ---
       JButton btnLancer = new JButton("Lancer la partie");
       GridBagConstraints gbc_btnLancer = new GridBagConstraints();
       gbc_btnLancer.insets = new Insets(10, 0, 10, 0);
       gbc_btnLancer.gridwidth = 2;
       gbc_btnLancer.gridx = 0;
       gbc_btnLancer.gridy = 3;
       frame.getContentPane().add(btnLancer, gbc_btnLancer);
      
       // CORRECTION : Utilisation d'une lambda pour simplifier le code
       btnLancer.addActionListener(e -> demarrerPartie());
   }
   private void demarrerPartie() {
       try {
           int taille = Integer.parseInt(tfTaille.getText());
          
           // On cache cette fenêtre de menu quand le jeu commence !
           frame.setVisible(false);
          
           joueur1 = creerJoueur(tfNomJoueur1.getText(), taille, j1Graphique.isSelected(), j1Texte.isSelected());
           joueur2 = creerJoueur(tfNomJoueur2.getText(), taille, j2Graphique.isSelected(), j2Texte.isSelected());
          
           // Lancer la boucle de jeu dans un Thread séparé
           // Sinon l'interface graphique gèlerait complètement.
           new Thread(() -> joueur1.jouerAvec(joueur2)).start();
          
       } catch (NumberFormatException e) {
           System.err.println("Erreur: La taille doit être un nombre entier.");
           // Si erreur, on garde la fenêtre ouverte
           frame.setVisible(true);
       }
   }
   private Joueur creerJoueur(String nom, int taille, boolean graphique, boolean texte) {
       // 1. Joueur Graphique
       if (graphique) {
           // FenetreJoueur gère elle-même le placement de ses bateaux dans son constructeur
           FenetreJoueur fen = new FenetreJoueur(nom, taille);
           fen.setVisible(true);
           return new JoueurGraphique(fen.getGrilleDefense(), fen.getGrilleTirs(), nom);
       }
       // 2. Joueur Auto ou Texte
       // CORRECTION CRITIQUE ICI :
       // Pour ces joueurs, la grille n'est pas gérée par une fenêtre.
       // On doit donc créer la grille ET placer les bateaux manuellement.
      
       int[] taillesNavires = {5, 4, 3, 3, 2}; // On utilise la liste standard
       GrilleNavale grille = new GrilleNavale(taille, taillesNavires);
      
       // SANS CETTE LIGNE, L'IA COMMENCE AVEC 0 BATEAU ET PERD DIRECTEMENT :
       grille.placementAuto(taillesNavires);
      
       // 3. Retourne le bon objet
       if (texte) {
            return new JoueurTexte(grille, nom);
       }
       return new JoueurAuto(grille, nom);
   }
}

