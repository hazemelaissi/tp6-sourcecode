package techstore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Client extends Personne {

    private ArrayList<Element> panier;
    private static int idFacture = 0;

    public Client(String cin, String nom, String prenom, Adresse adresse,
                  ArrayList<Element> panier) {
        super(cin, nom, prenom, adresse);
        this.panier = panier;
    }

    public Client(String cin, String nom, String prenom, Adresse adresse) {
        super(cin, nom, prenom, adresse);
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
            if (e.getReferenceArticle().equals(reference)) {
                return e;
            }
        }
        return null;
    }

    public void ajouterAuPanier(Stock stock, String reference, long quantite) {

        Element e = stock.trouverArticle(reference);

        if (e == null || quantite <= 0) {
            System.out.println("Article introuvable ou quantite invalide");
            return;
        }

        Element existe = trouverArticle(reference);
        long ancienneQuantite = existe == null ? 0 : existe.getQuantite();

        if (ancienneQuantite + quantite > e.getQuantite()) {
            System.out.println("Stock insuffisant");
            return;
        }

        if (existe != null) {
            existe.setQuantite(ancienneQuantite + quantite);
        } else {
            panier.add(new Element(e.getArticle(), quantite));
        }
    }

    public void mettreAjourQuantite(String reference, long nouvelleQuantite) {

        Element e = trouverArticle(reference);

        if (e == null || nouvelleQuantite <= 0) {
            System.out.println("Article introuvable ou quantite invalide");
            return;
        }

        e.setQuantite(nouvelleQuantite);
    }

    public void supprimerArticle(String reference) {
        Element e = trouverArticle(reference);

        if (e != null) {
            panier.remove(e);
        }
    }

    public void annulerCommande() {
        panier.clear();
    }

    @Override
    public String toString() {
        String resultat = super.toString() + "\nPanier :\n";

        for (Element e : panier) {
            resultat += e.toString() + "\n";
        }

        return resultat;
    }

    public void afficherMonPanier() {
        System.out.println(toString());
    }

    public void afficherStockCroissant(Stock stock) {
        stock.afficherCroissant();
    }

    public void afficherStockDecroissant(Stock stock) {
        stock.afficherDecroissant();
    }

    private double genererFacture() {

        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        String file = "Facture_" + idFacture + ".txt";

        for (Element e : panier) {
            total += e.getPrixArticle() * e.getQuantite();

            facture += e.getReferenceArticle()
                    + "\t" + e.getQuantite()
                    + "\t" + e.getPrixArticle() + "\n";
        }

        facture += "\nTotal : " + total;

        try {
            BufferedWriter br = new BufferedWriter(new FileWriter(file));
            br.write(facture);
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        idFacture++;
        return total;
    }

    public void finaliserCommande(Stock stock) {

        if (panier.isEmpty()) {
            System.out.println("Panier vide");
            return;
        }

        for (Element e : panier) {
            Element disponible = stock.trouverArticle(e.getReferenceArticle());

            if (disponible == null || disponible.getQuantite() < e.getQuantite()) {
                System.out.println("Stock insuffisant");
                return;
            }
        }

        double total = genererFacture();

        for (Element e : panier) {
            stock.retirerQuantite(e.getReferenceArticle(), e.getQuantite());
        }

        System.out.println("Total : " + total);
        panier.clear();
    }
}
