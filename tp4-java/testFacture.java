public class testFacture {
    public static void main(String[] args) {
        Produit ordinateur = new Produit("ordinateur", 150000, 2);
        client client1 = new client("premium");
        facture facture1 = new facture(client1, ordinateur);


        System.out.println("le montant initial de la facture est " +facture1.calculerMontantInitial()   );
        System.out.println("le montant de la remise client est " +facture1.calculerRemiseClient()   );
        System.out.println("le montant de la remise commerciale est " +facture1.calculerRemiseCommerciale()   );
        System.out.println("le montant de la remise totale est " +facture1.calculerRemiseTotale()   );       
        System.out.println("le montant final de la facture est " +facture1.calculerMontantFinal()   );

        System.out.println("\n");



Produit produit = new Produit("Sac", 25000, 2);

client client = new client("Fidele");

 facture facture = new facture(client, produit);


 System.out.println("le montant initial de la facture est " +facture.calculerMontantInitial()   );
        System.out.println("le montant de la remise client est " +facture.calculerRemiseClient()   );
        System.out.println("le montant de la remise commerciale est " +facture.calculerRemiseCommerciale()   );
        System.out.println("le montant de la remise totale est " +facture.calculerRemiseTotale()   );       
        System.out.println("le montant final de la facture est " +facture.calculerMontantFinal()   );


System.out.println("\n");
        System.out.println("-- facture ordinateur : quantite modifiee--");
        ordinateur.setQuantite(3);
        System.out.println("le montant initial de la facture est " +facture1.calculerMontantInitial()   );
        System.out.println("le montant de la remise client est " +facture1.calculerRemiseClient()   );
        System.out.println("le montant de la remise commerciale est " +facture1.calculerRemiseCommerciale()   );
        System.out.println("le montant de la remise totale est " +facture1.calculerRemiseTotale()   );       
        System.out.println("le montant final de la facture est " +facture1.calculerMontantFinal()   );
    }
}
