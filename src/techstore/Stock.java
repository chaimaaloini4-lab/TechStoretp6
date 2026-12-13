package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {
    private ArrayList<Element> articleList;

    public Stock() {
        this.articleList = new ArrayList<>();
    }

    public ArrayList<Element> getArticleList() {
        return articleList;
    }

    public void setArticleList(ArrayList<Element> articleList) {
        this.articleList = articleList;
    }

    public int getArticleNb() {
        return articleList.size();
    }

    public Element trouverArticle(String reference) {
        for (Element e : articleList) {
            if (e.getReferenceArticle().equalsIgnoreCase(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouterArticle(Article article, int quantite) {
        Element existant = trouverArticle(article.getReference());
        if (existant != null) {
            existant.setQuantite(existant.getQuantite() + quantite);
        } else {
            articleList.add(new Element(article, quantite));
        }
    }

    public void supprimerArticle(String reference) {
        Element existant = trouverArticle(reference);
        if (existant != null) {
            articleList.remove(existant);
            System.out.println("Article supprimé du stock.");
        } else {
            System.out.println("Article introuvable dans le stock.");
        }
    }

    @Override
    public String toString() {
        if (articleList.isEmpty()) {
            return "Le stock est vide.";
        }
        String description = "";
        for (Element e : articleList) {
            description += e.toString() + "\n";
        }
        return description;
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++) {
            articleDescription += articleTable[i].toString() + "\n";
        }
        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));
    }
}