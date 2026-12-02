
package techstore;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock stock = new Stock();

        Administrateur gerant = new Administrateur(
            "12345678",
            "Ali",
            "Ben Ali",
            new Adresse("Monastir", 5000),
            stock
        );

        Client client = new Client(
            "98765432",
            "Ahmed",
            "Mohamed",
            new Adresse("Sousse", 4000)
        );

        int choixPrincipal;

        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("0 : Gerant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");

            choixPrincipal = sc.nextInt();
            sc.nextLine();

            if (choixPrincipal == 0) {

                int choix;

                do {

                    System.out.println("\n===== MENU GERANT =====");
                    System.out.println("0 : Ajouter article");
                    System.out.println("1 : Modifier article");
                    System.out.println("2 : Supprimer article");
                    System.out.println("3 : Afficher stock");
                    System.out.println("4 : Afficher stock croissant");
                    System.out.println("5 : Afficher stock decroissant");
                    System.out.println("6 : Quitter");

                    choix = sc.nextInt();
                    sc.nextLine();

                    switch (choix) {

                        case 0:

                            System.out.print("Reference : ");
                            String ref = sc.nextLine();

                            System.out.print("Nom : ");
                            String nom = sc.nextLine();

                            System.out.print("Prix : ");
                            double prix = sc.nextDouble();

                            System.out.print("Quantite : ");
                            long qte = sc.nextLong();
                            sc.nextLine();

                            Article a = new Article(ref, nom, prix);

                            gerant.ajouterArticle(a, qte);
                            break;

                        case 1:

                            System.out.print("Reference : ");
                            ref = sc.nextLine();

                            System.out.print("Nouveau nom : ");
                            nom = sc.nextLine();

                            System.out.print("Nouveau prix : ");
                            prix = sc.nextDouble();

                            System.out.print("Nouvelle quantite : ");
                            qte = sc.nextLong();
                            sc.nextLine();

                            gerant.modifierArticle(ref, nom, prix, qte);
                            break;

                        case 2:

                            System.out.print("Reference : ");
                            ref = sc.nextLine();

                            gerant.supprimerArticle(ref);
                            break;

                        case 3:
                            gerant.afficherStock();
                            break;

                        case 4:
                            gerant.getStock().afficherCroissant();
                            break;

                        case 5:
                            gerant.getStock().afficherDecroissant();
                            break;
                    }

                } while (choix != 6);

            } else if (choixPrincipal == 1) {

                int choix;

                System.out.println("Bonjour cher client !");

                do {

                    System.out.println("\n===== MENU CLIENT =====");
                    System.out.println("0 : Ajouter un article au panier");
                    System.out.println("1 : Consulter mon panier");
                    System.out.println("2 : Consulter les articles en stock");
                    System.out.println("3 : Mettre a jour la quantite");
                    System.out.println("4 : Supprimer un article");
                    System.out.println("5 : Finaliser la commande");
                    System.out.println("6 : Annuler la commande");
                    System.out.println("7 : Quitter");

                    choix = sc.nextInt();
                    sc.nextLine();

                    switch (choix) {

                        case 0:

                            System.out.print("Reference : ");
                            String ref = sc.nextLine();

                            System.out.print("Quantite souhaitee : ");
                            long qte = sc.nextLong();
                            sc.nextLine();

                            client.ajouterAuPanier(stock, ref, qte);
                            break;

                        case 1:
                            client.afficherMonPanier();
                            break;

                        case 2:
                            stock.afficherCroissant();
                            break;

                        case 3:

                            System.out.print("Reference : ");
                            ref = sc.nextLine();

                            System.out.print("Nouvelle quantite : ");
                            qte = sc.nextLong();
                            sc.nextLine();

                            client.mettreAjourQuantite(ref, qte);
                            break;

                        case 4:

                            System.out.print("Reference : ");
                            ref = sc.nextLine();

                            client.supprimerArticle(ref);
                            break;

                        case 5:
                            client.finaliserCommande(stock);
                            break;

                        case 6:
                            client.annulerCommande();
                            break;
                    }

                } while (choix != 7);
            }

        } while (choixPrincipal != 2);

        sc.close();
    }
}
