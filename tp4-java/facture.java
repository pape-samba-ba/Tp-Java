public class facture {
    private client client;
    private Produit produit;

    public facture(client client, Produit produit) {
        this.client = client;
        this.produit = produit;
    }

    public client getClient() {
        return client;
    }
    public Produit getProduit() {
        return produit;
    }


    public double calculerMontantInitial() {
        return produit.calculerMontant();
    }


    public double determinerTauxRemmiseCommerciale(){
        double montant = calculerMontantInitial();
if (montant < 25000 ) {
        return 0.0;
    }

    else if (montant >= 25000 && montant < 50000) {
        return 5.0;
    }

    else if (montant >= 50000 && montant < 100000) {
        return 10.0;
    }

    else {
        return 15.0;
    }
}


public double calculerRemiseCommerciale() {
        double montantInitial = calculerMontantInitial();
        double tauxRemiseCommerciale = determinerTauxRemmiseCommerciale();
        return montantInitial * (tauxRemiseCommerciale / 100);
    }


    public double calculerRemiseClient() {
        double montantInitial = calculerMontantInitial();
        double tauxRemiseClient = client.determinerTauxRemiseClient();
        return montantInitial * (tauxRemiseClient / 100);
    }

    public double calculerRemiseTotale() {
        double remiseCommerciale = calculerRemiseCommerciale();
        double remiseClient = calculerRemiseClient();
        return remiseCommerciale + remiseClient;
    }

    public double calculerMontantFinal() {
        double montantInitial = calculerMontantInitial();
        double remise = calculerRemiseTotale();
        return montantInitial - remise;
    }
}
