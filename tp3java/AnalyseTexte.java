public class AnalyseTexte {
    public static void main(String[] args) {

       String text= args[0];

       int Nespace = 0;
    
       



        for (int i = 0; i < text.length(); i++) {
            System.out.println(text.charAt(i));

            if (text.charAt(i) == ' ') {
                Nespace = Nespace + 1;
                
                
            }
            
        }
        System.out.println(" on a " +Nespace +" espaces");
        
        

      


    }
    
}
