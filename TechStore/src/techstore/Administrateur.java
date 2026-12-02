
package techstore;

public class Administrateur extends Personne {

    private Stock stock;

    public Administrateur(String cin, String nom, String prenom,
                          Adresse adresse) {
        super(cin, nom, prenom, adresse);
        this.stock = new Stock();
    }

    public Administrateur(String cin, String nom, String prenom,
                          Adresse adresse, Stock stock) {
        super(cin, nom, prenom, adresse);
        this.stock = stock;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public void ajouterArticle(Article article, long quantite) {
        stock.ajouterArticle(article, quantite);
    }

    public void modifierArticle(String reference, String nom,
                                double prix, long quantite) {
        stock.modifierArticle(reference, nom, prix, quantite);
    }

    public void supprimerArticle(String reference) {
        stock.supprimerArticle(reference);
    }

    public void afficherStock() {
        System.out.println(stock);
    }

    @Override
    public String toString() {
        return super.toString() + "\nStock :\n" + stock;
    }
}
