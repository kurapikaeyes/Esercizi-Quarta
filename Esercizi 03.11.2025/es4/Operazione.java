import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

public class Operazione {
    private String causale;
    private double importo;
    private int tipo;
    private LocalDate data;
    private LocalTime ora;
    private boolean eseguita;

    public Operazione(String causale, double importo, int tipo) {
        this.causale = causale;
        this.importo = importo;
        if (tipo != 1 && tipo != 2) {
            this.tipo = 2;
        } else {
            this.tipo = tipo;
        }
        this.data = LocalDate.now();
        this.ora = LocalTime.now();
        this.eseguita = true;
    }

    public String getCausale() { return causale; }
    public double getImporto() { return importo; }
    public LocalDate getData() { return data; }
    public LocalTime getOra() { return ora; }
    public int getTipo() { return tipo; }
    public boolean isEseguita() { return eseguita; }
    public void setEseguita(boolean eseguita) { this.eseguita = eseguita; }

    public boolean isPrelievo() { return tipo == 1; }
    public boolean isDeposito() { return tipo == 2; }

    @Override
    public String toString() {
        String testoTipo = (tipo == 1 ? "Prelievo" : "Deposito");
        String stato = eseguita ? "" : " (NON ESEGUITA)";
        return testoTipo + " di " + String.format("%.2f", importo) + " €" + stato +
                ", effettuato il " + data + " alle ore " + ora +
                ", causale: " + causale;
    }
}
