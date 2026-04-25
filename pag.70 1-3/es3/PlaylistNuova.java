import java.time.Duration;
import java.util.ArrayList;

public class PlaylistNuova {
    private String nome;
    private ArrayList<Canzone> canzoni;
    private int brano_corrente;
    private String stato;
    private boolean stop_consecutivo;
    private final int MAX_CANZONI = 100;

    public PlaylistNuova (String nome, Canzone[] brani) {
        this.nome = nome;
        this.canzoni = new ArrayList<>();
        int conta = brani.length;
        if (conta > MAX_CANZONI) {
            conta = MAX_CANZONI;
        }
        for (int i = 0; i < conta; i++) {
            canzoni.add(brani[i]);
        }
        this.brano_corrente = 1;
        this.stato = "Stop";
        this.stop_consecutivo = false;
    }

    public Canzone getCanzone(int numero) {
        if (numero < 1 || numero > canzoni.size()) {
            return null;
        }
        return canzoni.get(numero - 1);
    }

    public boolean add(Canzone c) {
        if (canzoni.size() >= MAX_CANZONI) {
            return false;
        }
        canzoni.add(c);
        return true;
    }

    public int getQuantiBrani() {
        return canzoni.size();
    }

    public void play() {
        stato = "Play";
        stop_consecutivo = false;
    }

    public void pause() {
        if (!stato.equals("Stop")) {
            stato = "Pause";
        }
        stop_consecutivo = false;
    }

    public void stop() {
        if (stato.equals("Stop") && stop_consecutivo) {
            brano_corrente = 1;
        } else {
            stato = "Stop";
            stop_consecutivo = true;
        }
    }

    public void branoSuccessivo() {
        brano_corrente++;
        if (brano_corrente > canzoni.size()) {
            brano_corrente = 1;
        }
        stop_consecutivo = false;
    }

    public void branoPrecedente() {
        brano_corrente--;
        if (brano_corrente < 1) {
            brano_corrente = canzoni.size();
        }
        stop_consecutivo = false;
    }

    public Duration durataTotale() {
        Duration totale = Duration.ZERO;
        for (int i = 0; i < canzoni.size(); i++) {
            totale = totale.plus(canzoni.get(i).getDurata());
        }
        return totale;
    }

    @Override
    public String toString() {
        String descrizione = "Playlist " + nome + ", " + canzoni.size() + " brani, in " + stato;
        if (!canzoni.isEmpty() && brano_corrente >= 1 && brano_corrente <= canzoni.size()) {
            Canzone corrente = canzoni.get(brano_corrente - 1);
            descrizione += " sul brano " + corrente.getTitolo() + " di " + corrente.getArtista();
        }
        return descrizione;
    }
}
