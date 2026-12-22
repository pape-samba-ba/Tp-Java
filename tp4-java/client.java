public class client {
    private String typeClient;

public client(String typeClient) {
    this.typeClient = typeClient;
}

public String getTypeClient(){
    return typeClient;

}

public double determinerTauxRemiseClient(){
if (typeClient.trim().equalsIgnoreCase("standard")) {
    return 0;
    
}

else if (typeClient.trim().equalsIgnoreCase("fidele")) {

    return 5;
    
}

else if (typeClient.trim().equalsIgnoreCase("premium")) {

    return 10;
    
}
else 
    System.out.println("Erreur: Type de client invalide");
    return  -1;


 }


}
