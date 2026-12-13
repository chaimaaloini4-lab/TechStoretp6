package techstore;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Client extends Personne {
    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(int id, String nom, String prenom, String email, ArrayList<Element> panier) {
        super(id, nom, prenom, email);
        this.panier = (panier != null) ? panier : new ArrayList<>();
    }

    public Client(int id, String nom, String prenom, String email) {
        super(id, nom, prenom, email);
        this.panier = new ArrayList<>();
    }

    public ArrayList<Element> getPanier() {
        return panier;
    }

    public void setPanier(ArrayList<Element> panier) {
        this.panier = panier;
    }

    public Element trouverArticle(String reference) {
        for (Element e : panier) {
            if (e.getReferenceArticle().equalsIgnoreCase(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference, int quantiteSouhaitee) {
        Element elemStock = stock.trouverArticle(reference);
        if (elemStock == null) {
            System.out.println("Article introuvable dans le stock.");
            return;
        }
        if (quantiteSouhaitee <= 0 || elemStock.getQuantite() < quantiteSouhaitee) {
            System.out.println("Quantité indisponible en stock (disponible : " + elemStock.getQuantite() + ").");
            return;
        }

        Element existantPanier = trouverArticle(reference);
        if (existantPanier != null) {
            existantPanier.setQuantite(existantPanier.getQuantite() + quantiteSouhaitee);
        } else {
            panier.add(new Element(elemStock.getArticle(), quantiteSouhaitee));
        }
        System.out.println("Article ajouté au panier.");
    }

    public void mettreAjourQuantite(String reference, int nouvelleQuantite) {
        Element elem = trouverArticle(reference);
        if (elem == null) {
            System.out.println("Article non trouvé dans le panier.");
            return;
        }
        if (nouvelleQuantite <= 0) {
            panier.remove(elem);
            System.out.println("Article retiré du panier.");
        } else {
            elem.setQuantite(nouvelleQuantite);
            System.out.println("Quantité mise à jour.");
        }
    }

    public void supprimerArticle(String reference) {
        Element elem = trouverArticle(reference);
        if (elem != null) {
            panier.remove(elem);
            System.out.println("Article supprimé du panier.");
        } else {
            System.out.println("Article non trouvé dans le panier.");
        }
    }

    public void annulerCommande() {
        panier.clear();
        System.out.println("Commande annulée, le panier est maintenant vide.");
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Client [" + super.toString() + "]\nPanier :\n");
        if (panier.isEmpty()) {
            sb.append("  (Panier vide)\n");
        } else {
            for (Element e : panier) {
                sb.append("  - ").append(e.toString()).append("\n");
            }
        }
        return sb.toString();
    }

    public void afficherMonPanier() {
        System.out.println(this.toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    public double genererFacture() {
        double total = 0;
        StringBuilder facture = new StringBuilder("Article\t\tQuantite\tPrix unitaire\n");
        String path = "factures" + File.separator;
        File dossier = new File(path);
        if (!dossier.exists()) {
            dossier.mkdirs();
        }
        String file = path + "Facture_" + idFacture + ".txt";

        for (Element e : getPanier()) {
            total += e.getPrixArticle() * e.getQuantite();
            facture.append(e.getReferenceArticle())
                   .append("\t\t")
                   .append(e.getQuantite())
                   .append("\t\t")
                   .append(e.getPrixArticle())
                   .append("\n");
        }
        facture.append("\n--------------------------------------\n")
               .append("\t\tTotal :\t")
               .append(total);

        try (BufferedWriter br = new BufferedWriter(new FileWriter(file))) {
            br.write(facture.toString() + "\n\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
        idFacture++;
        return total;
    }

    public void finaliserCommande(Stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return;
        }
        double total = genererFacture();
        for (Element ePanier : panier) {
            Element eStock = stock.trouverArticle(ePanier.getReferenceArticle());
            if (eStock != null) {
                int reste = eStock.getQuantite() - ePanier.getQuantite();
                if (reste > 0) {
                    eStock.setQuantite(reste);
                } else {
                    stock.supprimerArticle(ePanier.getReferenceArticle());
                }
            }
        }
        panier.clear();
        System.out.println("Commande finalisée ! Total de l'achat : " + total);
    }
}