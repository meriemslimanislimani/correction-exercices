public class testcompte1 {
    public static void main(String[] args) {


        compte1 compte_a = new compte1("meriem");
        compte1 compte_b = new compte1("abir chelligue");


        compte_a.deposer(500);
        compte_b.deposer(1000);
        compte_b.retirer(50);
        compte_a.virervers(100, compte_b);


        System.out.println("etat des comptes :");
        compte_a.afficher();
        compte_b.afficher();
    }
}

