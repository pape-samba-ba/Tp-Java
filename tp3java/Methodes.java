public class Methodes {
    public static void main(String[] args) {
        double montant = calculerMontant(1500, 4);

 System.out.println(montant);

double montantremise = calculerRemise(montant, 25);

 afficheResultat(montant, montantremise);



 }

 public static double calculerMontant(double prix, int quantite) 
 {

 return prix * quantite;


    }

    public static double calculerRemise( double montantR , double taux)
     {
        return  (montantR * taux)/100;
     }

     public static void afficheResultat(double montantini, double montantremi)
     {
        System.out.println("le prix initial est " +montantini);
        System.out.println("le prix de remise  est " +montantremi);

        double montantfin = montantini - montantremi;

        System.out.println("le montant est  " +montantfin);
            }
}
