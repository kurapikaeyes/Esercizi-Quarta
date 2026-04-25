import java.time.Instant;
import java.util.ArrayList;
public class Logger {

    private int max_azioni;
    private ArrayList<Azione> azioni;

    public Logger(int max_azioni) {
        this.max_azioni = max_azioni;
        this.azioni = new ArrayList<>();
    }

    public boolean add(Azione a) {
        if (azioni.size() < max_azioni) {
            azioni.add(a);
            return true;
        } else {
            return false;
        }
    }

    public Azione get(int indice) {
        if (indice >= 0 && indice < azioni.size()) {
            return azioni.get(indice);
        } else {
            return null;
        }
    }

    public Azione[] getByAttenzione(int livello) {
        if (livello < 1 || livello > 5) {
            return new Azione[0];
        }

        int contatore = 0;
        for (int i = 0; i < azioni.size(); i++) {
            if (azioni.get(i).getLivello() == livello) {
                contatore++;
            }
        }

        Azione[] risultato = new Azione[contatore];
        int indice = 0;
        for (int i = 0; i < azioni.size(); i++) {
            if (azioni.get(i).getLivello() == livello) {
                risultato[indice] = azioni.get(i);
                indice++;
            }
        }
        return risultato;
    }

    public int size() {
        return azioni.size();
    }

    public boolean isEmpty() {
        return azioni.isEmpty();
    }

    public String toString() {
        int[] contatore = new int[6];
        for (int i = 0; i < azioni.size(); i++) {
            int livello = azioni.get(i).getLivello();
            if (livello >= 1 && livello <= 5) {
                contatore[livello]++;
            }
        }

        String result = "Numero totale di azioni: " + azioni.size() + "\n";
        for (int i = 1; i <= 5; i++) {
            if (contatore[i] == 1) {
                result += "Livello " + i + " : " + contatore[i] + " azione\n";
            } else {
                result += "Livello " + i + " : " + contatore[i] + " azioni\n";
            }
        }

        if (azioni.size() > 0) {
            Instant inizio = azioni.get(0).getDataOra();
            Instant fine = azioni.get(azioni.size() - 1).getDataOra();
            result += "Le azioni sono state memorizzate a partire dalle ore " + inizio +
                    " fino alle ore " + fine;
        }
        return result;
    }
}
