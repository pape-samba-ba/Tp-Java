 public class boucles {
public static void main(String[] args) {

for (int i = 1; i <= 10; i++) {

System.out.println(i);

}

System.out.println("les nombres pairs compris entre 2 et 20 sont ");
for (int i = 2; i <= 20 ; i++){

    if (i % 2 == 0) {
        System.out.println(i);
        
    }
}

System.out.println(" la boucle while ");
int compteur = 10;

 while (compteur >= 1) {

 System.out.println(compteur);

 compteur--;
 }


System.out.println("do while :");

 int compteurDoWhile = 1;

do {

 System.out.println(compteurDoWhile);

compteurDoWhile++;

 } while (compteurDoWhile <= 5);


System.out.println("somme de nombre");



int nombre1 =   Integer.parseInt(args[0]);
int somme = 0 ;

if (nombre1 <= 0) {
    System.out.println ("entrer un nombre positi en arguments");


}

else { 
    for (int i = 0; i <= nombre1;i++ )
    {
somme = somme + i;
    }
    System.out.println("la somme est " +somme);
}
}
 }