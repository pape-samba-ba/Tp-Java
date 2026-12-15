public class GestionFacture {
    public static void main(String[] args) {
        String nom_produit = args[0];
        double prixuni = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String type_Client = args[3];
        if (args.length != 4) {
            System.out.println("Erreur : vous devez fournir exactement 4 arguments.");
            return;
        }
        if (prixuni<=0) {
            System.out.println("erreur le prix unitaire doit être positif");
            return;
        } 
        if (quantite<=0) {
            System.out.println("erreur! la quantité doit être strictement positive");
            return;
        }
        if (!type_Client.equalsIgnoreCase("Standard") && !type_Client.equalsIgnoreCase("Fidele") &&!type_Client.equalsIgnoreCase("Premium")) {
            System.out.println("Erreur: Type de client invalide");
            return;
        }
        double montant = quantite *prixuni;
        double tauxRemise;
        if (montant <25000 ) {
            tauxRemise = 0;
        }
        else if (montant<50000 ) {
            tauxRemise = 0.05;
        }
        else if (montant<100000) {
            tauxRemise = 0.10;
        }
        else {
            tauxRemise = 0.15;
        }
        double montant_Commerciale = montant*tauxRemise;
        double remise_supp = 0;
       switch (type_Client) {
        case "Standard":
            remise_supp = 0;
            break;
        case "Fidele" :
            remise_supp = 0.05;
            break;
        case "Premium" :
            remise_supp = 0.1;
            break;
        default:
            System.out.println("type client invalide");
            break;
       }
        double montant_supplementaire =  montant*remise_supp;
        double montant_total_remise = montant_supplementaire + montant_Commerciale;
        double MontantFinal = montant - montant_total_remise;
        System.out.println("produit = " +nom_produit);
        System.out.println("prix unitaire = " +prixuni);
        System.out.println("la quantite = " +quantite);
        System.out.println("Type Client : "+type_Client);
        System.out.println("le montant initiale de la facture est " +montant);
        System.out.println("le taux de la remise commerciale est : "+tauxRemise+ "et le montant de le remise commerciale est : "+montant_Commerciale);
        System.out.println("le taux de la remise supplémentaire est : "+remise_supp+ "et le montant de le remise supplémentaire est : "+montant_supplementaire);
        System.out.println("le montant des remises est : "+montant_total_remise);
        System.out.println("le montant final à payer est : "+MontantFinal);




    } 
}
