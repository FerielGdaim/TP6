package techstore;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Client extends Personne{
	
	private ArrayList<Element> panier;
	private static int idFacture = 0;
    
    
    public Client(String cin, String nom, String prenom, Adresse adresse,ArrayList<Element> panier) {
    	super(cin,nom, prenom, adresse);
    	this.panier = panier;
    }

    public Client(String cin, String nom, String prenom, Adresse adresse) {
    	super(cin,nom, prenom, adresse);
    	this.panier = new ArrayList<Element>();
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
	 public void ajouterAuPanier(Stock stock, String reference,long quantite) {
	
		Element articleStock = stock.trouverArticle(reference);
	
		if (articleStock == null) {
		System.out.println("Article introuvable !");}
		
		if (quantite <= 0 || quantite > articleStock.getQuantite()) {
		System.out.println("Quantite indisponible !");}
		
		Element articlePanier = trouverArticle(reference);
		
		if (articlePanier != null) {
			if (articlePanier.getQuantite() + quantite > articleStock.getQuantite()) {
				System.out.println("Quantite insuffisante !");	
				articlePanier.incrementerQuantite(quantite);} 
		else {
			panier.add(new Element(
			articleStock.getArticle(), quantite));}
			System.out.println("Article ajoute au panier !");}
		}
	 
	 public void mettreAjourQuantite(String reference,long nouvelleQuantite) {
		 	Element e = trouverArticle(reference);
		 	if (e != null && nouvelleQuantite > 0) {
		 		e.setQuantite(nouvelleQuantite);
		 		System.out.println("Quantite modifiee !");} 
		 	else {
		System.out.println("Article introuvable ou quantite invalide !");}
	}
	 public void supprimerArticle(String reference) {
		 	Element e = trouverArticle(reference);
		 	if (e != null) {
		 		panier.remove(e);
		 		System.out.println("Article supprime du panier !");} 
		 	else {
	            System.out.println("Article introuvable !");
	        }
	 }
	 public void annulerCommande() {
	        panier.clear();
	        System.out.println("Panier vide !");
	 }
	 public void afficherMonPanier() {
	        System.out.println(toString());
	 }
	 @Override
	 public String toString() {
		 String dscp = super.toString();
		 dscp += "Mon panier :";
		 for (Element e : panier) {
	            dscp += e.toString() + "\n";}
		 		return dscp;
	    }
	 
	 public void afficherStockCr(Stock stock) {
	        stock.afficherCroissant();
	    }

	    public void afficherStockDecr(Stock stock) {
	        stock.afficherDecroissant();
	    }
	    
	    public double genererFacture() {

	        double total = 0;

	        String facture = "Article\tQuantite\tPrix unitaire\n";
	        String path = "factures/";

	        File dossier = new File(path);

	        if (!dossier.exists()) {
	            dossier.mkdirs();
	        }

	        String file = path + "Facture_" + idFacture + ".txt";

	        for (Element e : getPanier()) {

	            total += e.getPrixArticle() * e.getQuantite();

	            facture += e.getReferenceArticle()+ "\t" + e.getQuantite()+ "\t" + e.getPrixArticle()+ "\n";
	        }
	        	facture += "\n------------------------------\n";
	        	facture += "Total : " + total;

	        try {
	        	BufferedWriter br = new BufferedWriter(
	                new FileWriter(file)
	            );

	            br.write(facture);
	            br.close();

	            System.out.println("Facture generee : " + file);

	        } catch (IOException e) {

	            e.printStackTrace();
	        }

	        idFacture++;

	        return total;
	    }
	    public void finaliserCommande(Stock stock) {

	        if (panier.isEmpty()) {

	            System.out.println("Votre panier est vide !");
	            return;
	        }

	     
	        double total = genererFacture();

	        System.out.println("Total de votre achat : " + total + " DT");

	       
	        for (Element e : panier) {

	            Element articleStock =
	                stock.trouverArticle(e.getReferenceArticle());

	            if (articleStock != null) {

	                long reste = articleStock.getQuantite()
	                            - e.getQuantite();

	                if (reste == 0) {

	                    stock.supprimerArticle(
	                        e.getReferenceArticle()
	                    );

	                } else {

	                    articleStock.setQuantite(reste);
	                }
	            }
	        }

	        
	        panier.clear();

	        System.out.println("Commande finalisee avec succes !");
	    }
	}

	 	
				
		

		
