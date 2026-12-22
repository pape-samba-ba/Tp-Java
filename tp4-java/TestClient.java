public class TestClient {
    public static void main(String[] args) {
        client client1= new client("prem");
        client client2= new client("   fidele   ");
        client client3= new client("staNdArd");

        System.out.println("le type du client est " +client1.getTypeClient());
        System.out.println("le taux de remise du client est " +client1.determinerTauxRemiseClient());
        System.out.println("le type du client est " +client2.getTypeClient());
        System.out.println("le taux de remise du client est " +client2.determinerTauxRemiseClient());
        System.out.println("le type du client est " +client3.getTypeClient());
        System.out.println("le taux de remise du client est " +client3.determinerTauxRemiseClient());
    }
}
