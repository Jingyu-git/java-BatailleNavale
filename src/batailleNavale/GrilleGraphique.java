//avec nouveaux ajouts de Blagomira


package batailleNavale;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
class JButtonCoordonnee extends JButton {
  private Coordonnee c;
   public JButtonCoordonnee(Coordonnee c) {
      this.c = c;
  }
   public Coordonnee getCoordonnee() {
      return c;
  }
}
public class GrilleGraphique extends JPanel implements ActionListener {
  private static final long serialVersionUID = 8857166149660579225L;
   private JButton[][] cases;
  private Coordonnee coordonneeSelectionnee;
  private boolean[] casesJouees; //Suivi des cases déjà cliquées
  public GrilleGraphique(int taille) {
      try {
          UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
      } catch (ClassNotFoundException | InstantiationException
              | IllegalAccessException | UnsupportedLookAndFeelException e) {
          e.printStackTrace();
      }
      this.setLayout(new GridLayout(taille + 1, taille + 1));
      this.add(new JLabel());
      for (int i = 0; i < taille; i++) {
          JLabel lbl = new JLabel(String.valueOf((char) ('A' + i)));
          lbl.setHorizontalAlignment(JLabel.CENTER);
          this.add(lbl);
      }
    
      cases = new JButton[taille][taille];
      casesJouees = new boolean[taille * taille];  // Toutes les cases sont libres
      for (int i = 0; i < taille; i++) {
          JLabel lbl = new JLabel(String.valueOf(i + 1));
          lbl.setHorizontalAlignment(JLabel.CENTER);
          this.add(lbl);
          for (int j = 0; j < taille; j++) {
              cases[i][j] = new JButtonCoordonnee(new Coordonnee(i, j));
              this.add(cases[i][j]);
              cases[i][j].addActionListener(this);
          }
      }
      coordonneeSelectionnee = null;
  }
//  FIX: Colore UNIQUEMENT si case pas déjà jouée
  public void colorie(Coordonnee coord, Color color) {
      int index = coord.getLigne() * cases.length + coord.getColonne();
         // VÉRIF DOUBLE-CLIC
          cases[coord.getLigne()][coord.getColonne()].setBackground(color);
          casesJouees[index] = true; // MARQUER COMME JOUÉE
  
  }
  public void colorie(Coordonnee debut, Coordonnee fin, Color color) {
      for (int i = debut.getLigne(); i <= fin.getLigne(); i++) {
          for (int j = debut.getColonne(); j <= fin.getColonne(); j++) {
              int index = i * cases.length + j;
              if (!casesJouees[index]) {
                  cases[i][j].setBackground(color);
                  casesJouees[index] = true;
              }
          }
      }
  }
   //NOUVEAU: Vérifie si case déjà colorée//jouée
  public boolean estDejaColoree(Coordonnee coord) {
      int index = coord.getLigne() * cases.length + coord.getColonne();
      return casesJouees[index];
  }
  @Override
  public Dimension getPreferredSize() {
      Dimension d = super.getPreferredSize();
      d.setSize(d.width, d.width);
      return d;
  }
   //AMÉLIORÉ: Désactive UNIQUEMENT les cases non-jouées
  public void setClicActive(boolean active) {
      SwingUtilities.invokeLater(() -> {
          this.setEnabled(false);
          for (int i = 0; i < cases.length; i++) {
              for (int j = 0; j < cases[i].length; j++) {
                  int index = i * cases.length + j;
                  if (active && casesJouees[index]) {
                      cases[i][j].setEnabled(false);  //Cases déjà jouées = désactivées
                  } else {
                      cases[i][j].setEnabled(active);
                  }
              }
          }
          this.setEnabled(true);
      });
  }
  //ignore les clics sur cases déjà jouées
  @Override
  public void actionPerformed(ActionEvent e) {
      JButtonCoordonnee btn = (JButtonCoordonnee) e.getSource();
      Coordonnee c = btn.getCoordonnee();
      int index = c.getLigne() * cases.length + c.getColonne();
    
       //fix - Bloquer les double-clics
      if (casesJouees[index]) {
          System.out.println("Case déjà jouée: " + c);
          return;// IGNORE LE DOUBLE-CLIC
      }
    
      this.setClicActive(false);
      coordonneeSelectionnee = c;
      synchronized (this) {
          this.notifyAll();
      }
  }
  public synchronized Coordonnee getCoordonneeSelectionnee() {
      this.setClicActive(true);
      try {
          this.wait();
      } catch (InterruptedException ex) {
          throw new RuntimeException(ex);
      }
      return coordonneeSelectionnee;
  }
}

