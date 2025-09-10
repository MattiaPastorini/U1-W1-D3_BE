public class Main {
    public static void main(String[] args) {
        SIM sim = new SIM("3331234567");

        sim.ricarica(10);  // aggiungo credito

        sim.effettuaChiamata("3209876543", 5);
        sim.effettuaChiamata("3401122334", 2);
        sim.effettuaChiamata("3334445566", 3);
        sim.effettuaChiamata("3895566778", 10);
        sim.effettuaChiamata("3926677889", 1);
        sim.effettuaChiamata("3718899000", 4); // questa farà scivolare fuori la più vecchia

        sim.stampaDatiSIM();
    }
}