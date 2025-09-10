import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // Creo un cliente
        Cliente cliente1 = new Cliente("C001", "Mario", "Rossi", "mario.rossi@email.com", LocalDate.now());

        // Creo alcuni articoli
        Articolo a1 = new Articolo("A101", "Laptop", 999.99, 3);
        Articolo a2 = new Articolo("A102", "Mouse Wireless", 25.50, 10);
        Articolo a3 = new Articolo("A103", "Tastiera Meccanica", 75.00, 5);

        // Creo un carrello
        Carrello carrello1 = new Carrello(cliente1);

        // Aggiungo articoli
        carrello1.aggiungiArticolo(a1);
        carrello1.aggiungiArticolo(a2);
        carrello1.aggiungiArticolo(a2); // aggiungo un secondo mouse
        carrello1.aggiungiArticolo(a3);

        // Stampo i dati
        System.out.println(cliente1);
        carrello1.stampaCarrello();
    }
}