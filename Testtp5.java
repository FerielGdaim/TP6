package techstore;
import java.util.Scanner;
public class Testtp5 {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        Stock stock = new Stock();
	        Adresse adresse = new Adresse("Monastir", 5000);

	        Administrateur gerant =new Administrateur("Ali", "Ahmed", adresse, "14077766");
	        Client client =new Client("Sami", "Mohamed", null, adresse);
	        int choixPrincipal;
	        do {

	            System.out.println("MENU");
	            System.out.println("0 : Gerant");
	            System.out.println("1 : Client");
	            System.out.println("2 : Quitter");

	            System.out.print("Votre choix : ");
	            choixPrincipal = sc.nextInt();

	            switch (choixPrincipal) {

	                
	                case 0:

	                    int choixGerant;

	                    do {

	                        System.out.println("\n===== ESPACE GERANT =====");
	                        System.out.println("0 : Ajouter un article");
	                        System.out.println("1 : Modifier un article");
	                        System.out.println("2 : Supprimer un article");
	                        System.out.println("3 : Afficher le stock");
	                        System.out.println("4 : Quitter");

	                        System.out.print("Votre choix : ");
	                        choixGerant = sc.nextInt();

	                        switch (choixGerant) {

	                            case 0:

	                                sc.nextLine();

	                                System.out.print("Nom : ");
	                                String nom = sc.nextLine();

	                                System.out.print("Prix : ");
	                                double prix = sc.nextDouble();

	                                System.out.print("Quantite : ");
	                                long qte = sc.nextLong();

	                                gerant.ajouterArticle(nom, prix, qte);

	                                break;

	                            case 1:

	                                sc.nextLine();

	                                System.out.print("Reference : ");
	                                String ref = sc.nextLine();

	                                System.out.print("Nouveau nom : ");
	                                String nouveauNom = sc.nextLine();

	                                System.out.print("Nouveau prix : ");
	                                double nouveauPrix = sc.nextDouble();

	                                System.out.print("Nouvelle quantite : ");
	                                long nouvelleQte = sc.nextLong();

	                                gerant.modifierArticle(
	                                    ref, nouveauNom,
	                                    nouveauPrix, nouvelleQte
	                                );

	                                break;

	                            case 2:

	                                sc.nextLine();

	                                System.out.print("Reference : ");
	                                String reference = sc.nextLine();

	                                gerant.supprimerArticle(reference);

	                                break;

	                            case 3:

	                                gerant.afficherStock();

	                                break;

	                            case 4:

	                                System.out.println("Retour au menu principal.");

	                                break;

	                            default:

	                                System.out.println("Choix invalide !");
	                        }

	                    } while (choixGerant != 4);

	                    break;

	                // ESPACE CLIENT
	                case 1:

	                    int choixClient;

	                    System.out.println("\nBonjour cher client !");

	                    do {

	                        System.out.println("\n===== ESPACE CLIENT =====");

	                        System.out.println("0 : Ajouter un article au panier");
	                        System.out.println("1 : Consulter mon panier");
	                        System.out.println("2 : Consulter les articles en stock");
	                        System.out.println("3 : Mettre a jour la quantite");
	                        System.out.println("4 : Supprimer un article");
	                        System.out.println("5 : Finaliser la commande");
	                        System.out.println("6 : Annuler la commande");
	                        System.out.println("7 : Quitter");

	                        System.out.print("Votre choix : ");
	                        choixClient = sc.nextInt();

	                        switch (choixClient) {

	                            case 0:

	                                sc.nextLine();

	                                System.out.print("Reference : ");
	                                String ref = sc.nextLine();

	                                System.out.print("Quantite souhaitee : ");
	                                long qte = sc.nextLong();

	                                client.ajouterAuPanier(stock, ref, qte);

	                                break;

	                            case 1:

	                                client.afficherMonPanier();

	                                break;

	                            case 2:

	                                System.out.println("\n1 : Prix croissant");
	                                System.out.println("2 : Prix decroissant");

	                                int tri = sc.nextInt();

	                                if (tri == 1) {
	                                    client.afficherStockCr(stock);
	                                } else if (tri == 2) {
	                                    client.afficherStockDecr(stock);
	                                }

	                                break;

	                            case 3:

	                                sc.nextLine();

	                                System.out.print("Reference : ");
	                                String reference = sc.nextLine();

	                                System.out.print("Nouvelle quantite : ");
	                                long nouvelleQte = sc.nextLong();

	                                client.mettreAjourQuantite(
	                                    reference, nouvelleQte
	                                );

	                                break;

	                            case 4:

	                                sc.nextLine();

	                                System.out.print("Reference : ");
	                                String refSupp = sc.nextLine();

	                                client.supprimerArticle(refSupp);

	                                break;

	                            case 5:

	                                client.finaliserCommande(stock);

	                                break;

	                            case 6:

	                                client.annulerCommande();

	                                break;

	                            case 7:

	                                System.out.println("Retour au menu principal.");

	                                break;

	                            default:

	                                System.out.println("Choix invalide !");
	                        }

	                    } while (choixClient != 7);

	                    break;

	                case 2:

	                    System.out.println("Au revoir !");

	                    break;

	                default:

	                    System.out.println("Choix invalide !");
	            }

	        } while (choixPrincipal != 2);

	        sc.close();
	    }
	

	}


