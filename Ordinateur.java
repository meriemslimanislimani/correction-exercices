public class Ordinateur {
    int x;

    Ordinateur(int n) {
        x = n;
    }

    Ordinateur incrementer() {
        x++;
        return this;
    }

    int value() {
        return x;
    }
}

public class Exo13_2 {
    public static void main(String[] args) {
        Ordinateur c1, c2, c3;

        c1 = new Ordinateur(0);
        c1.incrementer();  // c1.x devient 1
        c2 = new Ordinateur(1); // c2.x devient 1
        c3 = c1; // c3 est maintenant une référence à c1, donc c3.x = 1

        // Comparaison de c1 et c3
        if (c1 == c3) {
            System.out.println("c1 et c3 sont égaux");
        } else {
            System.out.println("c1 et c3 ne sont pas égaux");
        }

        // Comparaison de la valeur de c1 et c2
        if (c1.value() == c2.value()) {
            System.out.println("c1 et c2 ont même valeur");
        } else {
            System.out.println("c1 et c2 n’ont pas même valeur");
        }


        if (c1 == c2) {
            System.out.println("c1 et c2 sont égaux");
        } else {
            System.out.println("c1 et c2 ne sont pas égaux");
        }


        c1.incrementer();  // c1.x devient 2
        if (c1.value() == c2.value()) {
            System.out.println("c1 et c2 ont même valeur");
        } else {
            System.out.println("c1 et c2 n’ont pas même valeur");
        }


        if (c1 == c3) {
            System.out.println("c1 et c3 sont égaux");
        } else {
            System.out.println("c1 et c3 ne sont pas égaux");
        }


        c1.incrementer(); // c1.x devient 3
        if (c1 == c3) {
            System.out.println("c1 et c3 sont égaux");
        } else {
            System.out.println("c1 et c3 ne sont pas égaux");
        }
    }
}
