package batailleNavale;
public class Navire {
	private Coordonnee debut;
	private Coordonnee fin;
	private Coordonnee[] partiesTouchees;
	private int nbTouchees;
	public Navire(Coordonnee debut, int longueur, boolean estVertical)
	{
		int finColonne;
		int finLigne;
		this.debut = debut;
		if (estVertical == false) {
			finColonne = this.debut.getColonne() + longueur -1;
			this.fin = new Coordonnee(this.debut.getLigne() , finColonne);
		}else
		{
			finLigne = this.debut.getLigne() + longueur - 1;
			this.fin = new Coordonnee(finLigne, this.debut.getColonne());
		}
		this.partiesTouchees = new Coordonnee[longueur];
		this.nbTouchees = 0;
	}
	@Override
	public String toString() {
		if (this.debut.getLigne() == this.fin.getLigne())
			return "Navire (" + this.debut+ ", " + (this.fin.getColonne()- this.debut.getColonne() + 1)+", " + " horizontal)";
		else
			return "Navire (" + this.debut+ ", " + (this.fin.getLigne()- this.debut.getLigne() + 1)+ ", " + " Vertical)";
	}
	public Coordonnee getDebut() {
		return this.debut;
	}	
	public Coordonnee getFin() {
		return this.fin;
	}
	public boolean contient(Coordonnee c) {
	    if (c == null)
	        return false;
	    // Horizontal
	    if (debut.getLigne() == fin.getLigne()) {
	        return c.getLigne() == debut.getLigne()
	            && c.getColonne() >= debut.getColonne()
	            && c.getColonne() <= fin.getColonne();
	    }
	    return c.getColonne() == debut.getColonne()
	            && c.getLigne() >= debut.getLigne()
	            && c.getLigne() <= fin.getLigne();
	    }
	public boolean touche(Navire n) {
		
	    // 1. 如果重叠，不算 touche
	    if (this.chevauche(n))
	        return false;
	    // 2. 扩展 this 的边界 1 格
	    int minL1 = this.debut.getLigne() - 1;
	    int maxL1 = this.fin.getLigne() + 1;
	    int minC1 = this.debut.getColonne() - 1;
	    int maxC1 = this.fin.getColonne() + 1;
	    // 3. n 的边界
	    int minL2 = n.getDebut().getLigne();
	    int maxL2 = n.getFin().getLigne();
	    int minC2 = n.getDebut().getColonne();
	    int maxC2 = n.getFin().getColonne();
	    // 4. 判断边界是否相交（不含对角线重叠）
	    boolean lignesOK = maxL1 >= minL2 && minL1 <= maxL2;
	    boolean colonnesOK = maxC1 >= minC2 && minC1 <= maxC2;
	    if (!lignesOK || !colonnesOK)
	        return false;
	   
	    boolean diagonale =
	            (maxL1 == minL2 - 1 || minL1 == maxL2 + 1) &&
	            (maxC1 == minC2 - 1 || minC1 == maxC2 + 1);
	    return !diagonale;
	}
	
	
	public boolean chevauche(Navire n) {
		if (this.debut.getColonne() <= n.getFin().getColonne() && this.fin.getColonne() >= n.getDebut().getColonne())
		{
			if (this.debut.getLigne() <= n.getFin().getLigne() && this.fin.getLigne() >= n.getDebut().getLigne())
					return true;
		}
		return false;
	}
	public boolean recoitTir(Coordonnee c) {
		if (this.contient(c))
		{
			for(int i = 0; i < this.nbTouchees ;i++ )
			{
				if (c.compareTo(partiesTouchees[i]) == 0)
						return true;
			}
			this.partiesTouchees[this.nbTouchees] = c;
			this.nbTouchees++;
			return true;
			
		}
		return false;
	}
	public boolean estTouche(Coordonnee c) {
		for(int i = 0; i < this.nbTouchees ;i++ )
		{
			if (c.compareTo(partiesTouchees[i]) == 0)
					return true;
		}
		return false;
	}
	public boolean estTouche() {
			return this.nbTouchees > 0;
	}
	public boolean estCoule() {
		return this.nbTouchees == this.partiesTouchees.length;
	}
}

