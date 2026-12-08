package tp7;
public class TestParcours {
    public static void main(String[] args) {

        partie2_1 p1 = new partie2_1("Médina historique", "Sousse", 90);
        partie2_1 p2 = new partie2_1("Corniche et port", "Mahdia", 60);

        ParcoursGuide pg1 = new ParcoursGuide("Amphithéâtre et musée", "El Jem", 120, "Youssef");

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(pg1);


        p2.setDuree(75);

        System.out.println("Après modification : " + p2);
    }
}