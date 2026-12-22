public class GestionFacture {
    public static void main(String[] args) {

        
         if (args.length != 4) {
            System.out.println("Erreur : nombre d'arguments incorrect. Veuillez fournir le nom du produit, le prix unitaire, la quantité et le type de client.");
            return;}

        String nom_produit = args[0];
       
       
        double prixuni = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String type_Client = args[3].trim();

         double tauxRemiseClient = determinerTauxRemiseClient(type_Client);
      
       if (verifierDonnees(nom_produit, prixuni, quantite, tauxRemiseClient)) {
            afficherFacture(nom_produit, prixuni, quantite, type_Client);
        } else {
            System.out.println("Erreur : les données saisies sont invalides.");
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


 public static double calculerMontantInitial(double prix, int quantite){

    return prix *quantite;
 }


 public static double determinerTauxRemiseCommerciale(double montant){

    if (montant < 25000) {
        return 0;
        
    }
    else if (montant >= 25000 && montant < 500000) {
        return 5;

        
    }

    else if (montant >= 50000 && montant < 100000) {
        return 10;

        
    }

    else {
        return 15;
        
    }
}


 




public static double determinerTauxRemiseClient(String typeClient){
if (typeClient.equalsIgnoreCase("standard")) {
    return 0;
    
}

else if (typeClient.equalsIgnoreCase("fidele")) {

    return 5;
    
}

else if (typeClient.equalsIgnoreCase("premium")) {

    return 10;
    
}
else 
    return  -1;


 }


 public static double calculerRemise(double montant, double taux){

    return (montant * taux)/100;

 }


 public static void afficherFacture(
 String nom, double prix,
int quantite, String typeClient)

{

        System.out.println("produit = " +nom);
        System.out.println("prix unitaire = " +prix);
        System.out.println("la quantite = " +quantite);
        System.out.println("Type Client : "+typeClient);
          System.out.println("le montant initiale de la facture est " +calculerMontantInitial(prix, quantite)   );

         System.out.println("le taux de la remise commerciale est : "+determinerTauxRemiseCommerciale(calculerMontantInitial(prix, quantite))   + "et le montant de le remise commerciale est : "+calculerRemise(calculerMontantInitial(prix, quantite), determinerTauxRemiseCommerciale(calculerMontantInitial(prix, quantite)))  );
        
         System.out.println("le taux de la remise supplémentaire est : "+determinerTauxRemiseClient(typeClient)+ "et le montant de le remise supplémentaire est : "+calculerRemise(calculerMontantInitial(prix, quantite), determinerTauxRemiseClient(typeClient))); 
         System.out.println("le montant des remises est : "+(calculerRemise(calculerMontantInitial(prix, quantite), determinerTauxRemiseCommerciale(calculerMontantInitial(prix, quantite))) + calculerRemise(calculerMontantInitial(prix, quantite), determinerTauxRemiseClient(typeClient))) );    
           System.out.println("le montant final à payer est : "+(calculerMontantInitial(prix, quantite) - (calculerRemise(calculerMontantInitial(prix, quantite), determinerTauxRemiseCommerciale(calculerMontantInitial(prix, quantite))) + calculerRemise(calculerMontantInitial(prix, quantite),determinerTauxRemiseClient(typeClient)))));
}


}

