package techstore;

public class ComposantStockage extends Article implements Garantissable {
    private int capacite;
    

    @Override
	public String toString() {
		return "ComposantStockage [capacite=" + capacite + "]";
	}


	public ComposantStockage(int id, String nom, String reference, double prix, int capacite) {
		super(id, nom, reference, prix);
		this.capacite = capacite;
	}


	@Override
    public int garantirAppareil() {
        if (capacite <= 500) {
            return 1;
        }
        return 2;
    }
}