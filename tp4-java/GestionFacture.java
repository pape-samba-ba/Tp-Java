public class GestionFacture {
    public static void main(String[] args) {


        
         if (args.length != 4) {
            System.out.println("Erreur : nombre d'arguments incorrect. \n Veuillez fournir le nom du produit, le prix unitaire, la quantité et le type de client.");
            return;}

        String nom_produit = args[0];
       
       
        double prixuni = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String type_Client = args[3].trim();

        client client = new client(type_Client);
       double tauxRemiseClient = client.determinerTauxRemiseClient();
      
       if (verifierDonnees(nom_produit, prixuni, quantite, tauxRemiseClient)) {
        Produit produit = new Produit(nom_produit, prixuni, quantite);
        facture facture = new facture(client, produit);
            afficherFacture(facture);
        } 
        
       
        
        else {
            System.out.println("Erreur : les données saisies sont invalides.");
            return ;
        }

    } 




    public static String normaliserNomProduit(String nom){

        return nom.trim();



    }



 public static boolean verifierDonnees(String nom, double prix,int quantite, double tauxRemiseClient)
 {

    
 if (normaliserNomProduit(nom).length() == 0) {
            System.out.println("Erreur : le nom du produit est vide.");
            return false;
        }
        if (prix<=0) {
            System.out.println("erreur le prix unitaire doit être positif");
            return false;
        } 
        if (quantite<=0) {
            System.out.println("erreur! la quantité doit être strictement positive");
            return false;
        }
        if (tauxRemiseClient == -1) {
            System.out.println("Erreur: Type de client invalide");
            return false;
        }

        return true;    


 }







 









 public static void afficherFacture(facture Facture)

{

        System.out.println("produit = " +Facture.getProduit().getnom());  
        System.out.println("prix unitaire = " +Facture.getProduit().getPrixuni());
        System.out.println("la quantite = " +Facture.getProduit().getQuantite());
        System.out.println("Type Client : "+Facture.getClient().getTypeClient());
          System.out.println("le montant initiale de la facture est " +Facture.calculerMontantInitial()   );

         System.out.println("le taux de la remise commerciale est : "+Facture.determinerTauxRemmiseCommerciale() + " et le montant de le remise commerciale est : "+Facture.calculerRemiseCommerciale()); 
        
         System.out.println("le taux de la remise supplémentaire est : "+Facture.getClient().determinerTauxRemiseClient()+ " et le montant de le remise supplémentaire est : "+Facture.calculerRemiseClient()); 
         System.out.println("le montant des remises est : "+Facture.calculerRemiseTotale());    
           System.out.println("le montant final à payer est : "+Facture.calculerMontantFinal());
}


}

