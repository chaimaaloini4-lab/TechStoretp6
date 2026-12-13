package techstore;

public class Administrateur extends Personne {
    private Stock stock;

    public Administrateur(int id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
        this.stock = new Stock();
    }

    public Administrateur(int id, String nom, String prenom, String email, Stock stock) {
        super(id, nom, prenom, email);
        this.stock = (stock != null) ? stock : new Stock();
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public void ajouterArticle(Article article, int quantite) {
        if (article != null && quantite > 0) {
            stock.ajouterArticle(article, quantite);
        }
    }

    public void modifierArticle(String reference, String nouveauNom, double nouveauPrix, int nouvelleQuantite) {
        Element elem = stock.trouverArticle(reference);
        if (elem != null && elem.getArticle() != null) {
            elem.getArticle().setNom(nouveauNom);
            elem.getArticle().setPrix(nouveauPrix);
            elem.setQuantite(nouvelleQuantite);
            System.out.println("Article mis à jour avec succès.");
        } else {
            System.out.println("Article avec la référence '" + reference + "' introuvable.");
        }
    }

    public void supprimerArticle(String reference) {
        stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock.toString());
    }

    @Override
    public String toString() {
        return "Administrateur [" + super.toString() + "]\nStock :\n" + stock.toString();
    }
}