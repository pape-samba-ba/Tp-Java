

public class chaines {


public static void main(String[] args) {
 String texte = args[0];
 int taille = texte.trim().length() - 1;
 



 System.out.println(texte);
 System.out.println(texte.length());
 System.out.println(texte.toUpperCase());
 System.out.println(texte.trim());
 System.out.println(texte.trim().length());
 System.out.println(texte.trim().toLowerCase());
 System.out.println(texte.trim().charAt(0));
 System.out.println(texte.trim().charAt((taille)));
 System.out.println(texte.trim().charAt(0));   
 System.out.println(texte.trim().charAt(1));
 System.out.println(texte.trim().charAt(2));
 System.out.println(texte.trim().charAt(3));
System.out.println(texte.trim().contains("java"));


String typeClient1 = "Premium";
String typeClient2 = "premium";

System.out.println(typeClient1.equals(typeClient2));
System.out.println(typeClient1.equalsIgnoreCase(typeClient2));

}
}