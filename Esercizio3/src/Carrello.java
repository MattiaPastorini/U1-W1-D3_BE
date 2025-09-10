import java.util.ArrayList;
import java.util.List;

public class Carrello {
    private Cliente clienteAssociato;
    private List<Articolo> articoli;

    public Carrello(Cliente clienteAssociato) {
        this.clienteAssociato = clienteAssociato;
        this.articoli = new ArrayList<>();
    }

    public void aggiungiArticolo(Articolo articolo) {
        if (articolo.getPezziDisponibili() > 0) {
            articoli.add(articolo);
            articolo.setPezziDisponibili(articolo.getPezziDisponibili() - 1); // scala dal magazzino
        } else {
            System.out.println("Articolo non disponibile: " + articolo.getDescrizione());
        }
    }

    public double calcolaTotale() {
        double totale = 0;
        for (Articolo a : articoli) {
            totale += a.getPrezzo();
        }
        return totale;
    }

    public void stampaCarrello() {
        System.out.println("Carrello di " + clienteAssociato.getNome() + " " + clienteAssociato.getCognome());
        if (articoli.isEmpty()) {
            System.out.println("Carrello vuoto.");
        } else {
            for (Articolo a : articoli) {
                System.out.println(" - " + a.getDescrizione() + " (" + a.getPrezzo() + "€)");
            }
            System.out.println("Totale: " + calcolaTotale() + "€");
        }
    }
}