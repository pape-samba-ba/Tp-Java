public class condition {
    public static void main(String[] args) {
        int age = 20;
        boolean inscrit = true;
        boolean boursier = false;
        System.out.println("L'étudiant est majeur et inscrit : "+ (inscrit && age>=18 ));
        System.out.println("L'étudiant est  inscrit ou boursier : "+ (inscrit || boursier  ));
        System.out.println("L'etdiant n'est pas inscrit : "+ !inscrit);
        System.out.println("L'étudiant est majeur, inscrit et non boursier : "+(age>=18 && inscrit && !boursier));
    }
}
