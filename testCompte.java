public class testeCompte {
    public static void main (String[] args)
    {

        // ===== Question (a) =====
        // La méthode virement fait intervenir deux comptes :
        // 1. le compte source (this)
        // 2. le compte destination (paramètre)
        // Elle retire le montant du premier et le dépose sur le second.



        Compte Compte1 = new Compte();
        Compte Compte2 = new Compte();


        Compte1.deposer(500);


        Compte2.deposer(1000);


        Compte2.retirer(10);


        Compte1.virerVers(75, Compte2);


        System.out.println("Solde du premier compte :");
        Compte1.afficher();
        System.out.println("Solde du second compte :");
        Compte2.afficher();



        Compte[] comptes = new Compte[10];


        for (int i = 0; i < comptes.length; i++) {
            comptes[i] = new Compte();
            int montantDepot = 200 + 100 * i;
            comptes[i].deposer(montantDepot);
        }


        for (int i = 0; i < comptes.length; i++) {
            for (int j = i + 1; j < comptes.length; j++) {
                comptes[i].virerVers(20, comptes[j]);
            }
        }

        System.out.println("\n=== Soldes finaux des 10 comptes ===");
        for (int i = 0; i < comptes.length; i++) {
            System.out.println ("Compte " + i + " : ");
            comptes[i].afficher();
        }
    }
}

