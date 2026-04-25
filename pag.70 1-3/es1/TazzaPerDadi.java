import java.util.ArrayList;

public class TazzaPerDadi {

    private int capienza_max;
    private ArrayList<Dado> dadi;

    public TazzaPerDadi(int capienza_max) {
        this.capienza_max = capienza_max;
        this.dadi = new ArrayList<>();
    }

    public TazzaPerDadi(int n, int f) {
        this.capienza_max = n;
        this.dadi = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            dadi.add(new Dado(f));
        }
    }

    public boolean add(Dado d) {
        if (dadi.size() < capienza_max) {
            dadi.add(d);
            return true;
        } else {
            return false;
        }
    }

    public int quanti() {
        return dadi.size();
    }

    public int size() {
        return capienza_max;
    }

    public boolean isEmpty() {
        if (dadi.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public int getMassimo() {
        int somma = 0;
        for (int i = 0; i < dadi.size(); i++) {
            Dado d = dadi.get(i);
            somma = somma + d.getFacce();
        }
        return somma;
    }

    public int getMinimo() {
        return dadi.size();
    }

    public int lancia() {
        int somma = 0;
        for (int i = 0; i < dadi.size(); i++) {
            Dado d = dadi.get(i);
            somma = somma + d.lancia();
        }
        return somma;
    }

    public String toString() {
        if (dadi.isEmpty()) {
            return "La tazza è vuota (capienza massima: " + capienza_max + " dadi).";
        }

        boolean tutti_uguali = true;
        int facce_rif = dadi.get(0).getFacce();
        for (int i = 0; i < dadi.size(); i++) {
            if (dadi.get(i).getFacce() != facce_rif) {
                tutti_uguali = false;
                break;
            }
        }

        if (tutti_uguali && dadi.size() == capienza_max) {
            return "Questa tazza contiene esattamente " + capienza_max +
                    " dadi, tutti con " + facce_rif + " facce.";
        } else {
            String finale = "Questa tazza può contenere al massimo " + capienza_max + " dadi.\n";
            finale += "Dadi attualmente contenuti: " + dadi.size() + "\n";
            finale += "Lista dei dadi:\n";
            for (int i = 0; i < dadi.size(); i++) {
                finale += "- dado da " + dadi.get(i).getFacce() + "\n";
            }
            return finale;
        }
    }
}