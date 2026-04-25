import java.time.Instant;
public class Azione {

    private String descrizione;
    private Instant data_ora;
    private int livello;

    public Azione(String descrizione, int livello) {
        this.descrizione = descrizione;
        this.livello = livello;
        this.data_ora = Instant.now();
    }

    public String getDescrizione() {
        return descrizione;
    }

    public Instant getDataOra() {
        return data_ora;
    }

    public int getLivello() {
        return livello;
    }

    public String toString() {
        String livello_descrizione;
        switch (livello) {
            case 1 -> livello_descrizione = "nessun problema";
            case 2 -> livello_descrizione = "annotazione";
            case 3 -> livello_descrizione = "evento moderato";
            case 4 -> livello_descrizione = "evento grave";
            case 5 -> livello_descrizione = "evento critico";
            default -> livello_descrizione = "livello sconosciuto";
        }
        return "Descrizione: " + descrizione + "\n" +
                data_ora + "\n" +
                livello_descrizione;
    }
}