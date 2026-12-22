

public class Produit {
    
    private String nom;

    private double prixuni;
    private int quantite;

    public Produit(String Nom, double Prixuni, int Quantite){
        nom = Nom;
        prixuni = Prixuni;
        quantite = Quantite;

    }

    public String getnom(){
        return nom;
    }

    public double getPrixuni() {
        return prixuni;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setNom(String Nom){
        nom = Nom;
    }

    public void setPrixuni(double Prixuni) {
        prixuni = Prixuni;
    }

    public void setQuantite(int Quantite) {
        quantite = Quantite;
    }

    public double calculerMontant()
    {
        return quantite * prixuni;
    }
}
