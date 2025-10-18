public class compte1 {
    int solde = 0;
    String nom_titulaire;


    public compte1(String nom) {
        nom_titulaire = nom;
    }

    void deposer(int montant) {
        solde = solde + montant;
    }

    void retirer(int montant) {
        solde = solde - montant;
    }

    void virervers(int montant, compte1 destination) {
        this.retirer(montant);
        destination.deposer(montant);
    }

    void afficher() {
        System.out.println("titulaire : " + nom_titulaire + " | solde : " + solde + " euros");
    }
}

