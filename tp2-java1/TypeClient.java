public class TypeClient {
    public static void main(String[] args) {
        String type = args[0];
        switch (type) {
            case "Standard":
                System.out.println("Le client est standard et son taux de remise est : 0%");
                break;
            case "Fidele":
                System.out.println("le clent est fidèle et son taux de remise est 5%");
                break;
            case "Premium" :
                System.out.println("Le client est dans la catégorie premium et son taux de remise est de 10%");
                break;
            default:
                System.out.println("Type de client inconnu");
                break;
        }
    }
    
}
