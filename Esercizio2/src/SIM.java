import java.util.ArrayList;
import java.util.List;

public class SIM {
    private String numeroTelefono;
    private double credito;
    private List<Chiamata> ultimeChiamate;

    // Costruttore
    public SIM(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
        this.credito = 0.0;
        this.ultimeChiamate = new ArrayList<>();
    }

    // Aggiungere credito
    public void ricarica(double importo) {
        this.credito += importo;
    }

    // Effettuare chiamata (simulazione)
    public void effettuaChiamata(String numero, int durata) {
        Chiamata chiamata = new Chiamata(durata, numero);

        // manteniamo massimo 5 chiamate
        if (ultimeChiamate.size() == 5) {
            ultimeChiamate.remove(0); // rimuove la più vecchia
        }
        ultimeChiamate.add(chiamata);

        // opzionale: scalare credito (es. 0.2€/min)
        this.credito -= durata * 0.20;
    }

    // Stampa dati SIM
    public void stampaDatiSIM() {
        System.out.println("Numero di telefono: " + numeroTelefono);
        System.out.println("Credito disponibile: " + credito + " €");
        System.out.println("Ultime chiamate:");
        if (ultimeChiamate.isEmpty()) {
            System.out.println("Nessuna chiamata effettuata");
        } else {
            for (Chiamata c : ultimeChiamate) {
                System.out.println(" - " + c);
            }
        }
    }
}