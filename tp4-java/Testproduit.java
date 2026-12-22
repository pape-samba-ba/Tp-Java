
public class Testproduit {

    public static void main(String[] args) {
        
        Produit cahier = new Produit("cahier", 1500, 4);
        Produit stylo = new Produit("stylo", 500, 10);

        System.out.println("nom " +cahier.getnom());
        System.out.println("prix unitaire " +cahier.getPrixuni());
        System.out.println("quantite " +cahier.getQuantite());

        double montant = cahier.calculerMontant();

            System.out.println("le prix total est " +montant);

        System.out.println("");

            cahier.setPrixuni(3000);

              System.out.println("nom " +cahier.getnom());
        System.out.println("prix unitaire " +cahier.getPrixuni());
        System.out.println("quantite " +cahier.getQuantite());

        double montant1 = cahier.calculerMontant()  ;

            System.out.println("le prix total est " +montant1);



System.out.println("");

            
        System.out.println("nom " +stylo.getnom());
        System.out.println("prix unitaire " +stylo.getPrixuni());
        System.out.println("quantite " +stylo.getQuantite());

        double montantstylo = stylo.calculerMontant();

            System.out.println("le prix total est " +montantstylo + "\n");

System.out.println("");
            stylo.setQuantite(100);

             System.out.println("nom " +stylo.getnom());
        System.out.println("prix unitaire " +stylo.getPrixuni());
        System.out.println("quantite " +stylo.getQuantite());

        double montantstylo1 = stylo.calculerMontant();

            System.out.println("le prix total est " +montantstylo1);


    }

    

    
}