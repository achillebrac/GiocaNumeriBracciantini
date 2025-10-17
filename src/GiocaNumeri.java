public class GiocaNumeri {
    public static void main(String[] args) {

        System.out.println("Inizia il gioco");
        Giocatore g1 = new Giocatore("Mario");
        Giocatore g2 = new Giocatore("Bros");
        g1.start();
        g2.start();
        System.out.println("finsce il gioco");
    }
}