
package techstore;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Stock stock = new Stock();
        stock.ajouterArticle(new ComposantStockage(1, "SSD NVMe 512Go", "REF01", 120.0, 512), 10);
        stock.ajouterArticle(new ComposantStockage(2, "SSD SATA 1To", "REF02", 210.0, 1024), 6);
        stock.ajouterArticle(new ComposantStockage(3, "Disque Externe 2To", "REF03", 85.0, 2048), 4);
        Administrateur gerant = new Administrateur(1, "Admin", "TechStore", "admin@techstore.tn", stock);
        Client client = new Client(2, "Client", "TechStore", "client@techstore.tn");

        int choixPrincipal;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("0 : Gérant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            System.out.print("Votre choix : ");
            choixPrincipal = scanner.nextInt();
            scanner.nextLine();

            if (choixPrincipal == 0) {
                int choixGerant;
                do {
                    System.out.println("\n--- MENU GÉRANT ---");
                    System.out.println("1 : Afficher le stock");
                    System.out.println("2 : Modifier un article (par référence)");
                    System.out.println("3 : Supprimer un article (par référence)");
                    System.out.println("4 : Afficher les informations de l'administrateur et du stock");
                    System.out.println("0 : Quitter (retour au menu principal)");
                    System.out.print("Votre choix : ");
                    choixGerant = scanner.nextInt();
                    scanner.nextLine();

                    switch (choixGerant) {
                        case 1:
                            gerant.afficherStock();
                            break;
                        case 2:
                            System.out.print("Référence de l'article : ");
                            String refMod = scanner.nextLine();
                            System.out.print("Nouveau nom : ");
                            String nomMod = scanner.nextLine();
                            System.out.print("Nouveau prix : ");
                            double prixMod = scanner.nextDouble();
                            System.out.print("Nouvelle quantité : ");
                            int qteMod = scanner.nextInt();
                            scanner.nextLine();
                            gerant.modifierArticle(refMod, nomMod, prixMod, qteMod);
                            break;
                        case 3:
                            System.out.print("Référence de l'article à supprimer : ");
                            String refSup = scanner.nextLine();
                            gerant.supprimerArticle(refSup);
                            break;
                        case 4:
                            System.out.println(gerant.toString());
                            break;
                        case 0:
                            System.out.println("Retour au menu principal...");
                            break;
                        default:
                            System.out.println("Choix invalide.");
                    }
                } while (choixGerant != 0);

            } else if (choixPrincipal == 1) {
                System.out.println("\nBonjour cher/chère client(e)");
                int choixClient;
                do {
                    System.out.println("\n--- MENU CLIENT ---");
                    System.out.println("0 : Ajouter un article au panier");
                    System.out.println("1 : Consulter mon panier");
                    System.out.println("2 : Consulter les articles en stock");
                    System.out.println("3 : Mettre à jour la quantité d’un article dans le panier");
                    System.out.println("4 : Supprimer un article du panier");
                    System.out.println("5 : Finaliser la commande");
                    System.out.println("6 : Annuler la commande");
                    System.out.println("7 : Quitter");
                    System.out.print("Votre choix : ");
                    choixClient = scanner.nextInt();
                    scanner.nextLine();

                    switch (choixClient) {
                        case 0:
                            System.out.print("Référence de l'article : ");
                            String refAjout = scanner.nextLine();
                            System.out.print("Quantité souhaitée : ");
                            int qteAjout = scanner.nextInt();
                            scanner.nextLine();
                            client.ajouterAuPanier(stock, refAjout, qteAjout);
                            break;
                        case 1:
                            client.afficherMonPanier();
                            break;
                        case 2:
                            System.out.println("Affichage du stock : 1 = Ordre croissant | 2 = Ordre décroissant | 3 = Ordre normal");
                            int ordre = scanner.nextInt();
                            scanner.nextLine();
                            if (ordre == 1) {
                                client.afficherStockCroissant(stock);
                            } else if (ordre == 2) {
                                client.afficherStockDecroissant(stock);
                            } else {
                                System.out.println(stock.toString());
                            }
                            break;
                        case 3:
                            System.out.print("Référence de l'article : ");
                            String refMaj = scanner.nextLine();
                            System.out.print("Nouvelle quantité : ");
                            int qteMaj = scanner.nextInt();
                            scanner.nextLine();
                            client.mettreAjourQuantite(refMaj, qteMaj);
                            break;
                        case 4:
                            System.out.print("Référence de l'article à supprimer du panier : ");
                            String refSupP = scanner.nextLine();
                            client.supprimerArticle(refSupP);
                            break;
                        case 5:
                            client.finaliserCommande(stock);
                            break;
                        case 6:
                            client.annulerCommande();
                            break;
                        case 7:
                            System.out.println("Retour au menu principal...");
                            break;
                        default:
                            System.out.println("Choix invalide.");
                    }
                } while (choixClient != 7);
            }
        } while (choixPrincipal != 2);

        System.out.println("Application fermée.");
        scanner.close();
    }
}