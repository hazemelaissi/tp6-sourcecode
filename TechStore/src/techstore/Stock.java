
package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Stock {

    private ArrayList<Element> articleList;

    public Stock() {
        articleList = new ArrayList<>();
    }

    public Stock(ArrayList<Element> articleList) {
        this.articleList = articleList;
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

    public void ajouterArticle(Article article, long quantite) {

        if (quantite <= 0) {
            System.out.println("Quantite invalide !");
            return;
        }

        Element e = trouverArticle(article.getReference());

        if (e != null) {
            e.setQuantite(e.getQuantite() + quantite);
        } else {
            articleList.add(new Element(article, quantite));
        }
    }

    public Element trouverArticle(String reference) {

        for (Element e : articleList) {
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }

        return null;
    }

    public void modifierArticle(String reference, String nom,
                                double prix, long quantite) {

        Element e = trouverArticle(reference);

        if (e != null) {
            e.getArticle().setNom(nom);
            e.getArticle().setPrix(prix);
            e.setQuantite(quantite);
        } else {
            System.out.println("Article introuvable !");
        }
    }

    public void supprimerArticle(String reference) {

        Element e = trouverArticle(reference);

        if (e != null) {
            articleList.remove(e);
        } else {
            System.out.println("Article introuvable !");
        }
    }

    public void retirerQuantite(String reference, long quantite) {

        Element e = trouverArticle(reference);

        if (e != null) {
            e.setQuantite(e.getQuantite() - quantite);

            if (e.getQuantite() <= 0) {
                articleList.remove(e);
            }
        }
    }

    public String toString(Element[] articleTable) {

        String description = "";

        for (int i = 0; i < articleTable.length; i++) {
            description += articleTable[i].toString() + "\n";
        }

        return description;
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

        Arrays.sort(
            articleTable,
            Collections.reverseOrder(new SortbyPrice())
        );

        System.out.println(toString(articleTable));
    }

    @Override
    public String toString() {

        String description = "";

        for (Element e : articleList) {
            description += e.toString() + "\n";
        }

        return description;
    }
}
