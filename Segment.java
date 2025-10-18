public class Segment {

    private int ext1, ext2;


    public Segment(int ext1, int ext2) {
        this.ext1 = ext1;
        this.ext2 = ext2;
    }

    // Accesseur (get) pour ext1
    public int getExt1() {
        return ext1;
    }

    // Accesseur (get) pour ext2
    public int getExt2() {
        return ext2;
    }


    public void setExt1(int ext1) {
        this.ext1 = ext1;
    }


    public void setExt2(int ext2) {
        this.ext2 = ext2;
    }


    public int longueur() {
        return Math.abs(ext2 - ext1); 


    public boolean appartient(int point) {
        // Vérifie si le point est compris entre ext1 et ext2
        return (point >= Math.min(ext1, ext2)) && (point <= Math.max(ext1, ext2));
    }



    public String toString() {
        return "Segment d'extrémités (" + ext1 + ", " + ext2 + ")";
    }
}

