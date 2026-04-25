public class LineaSpezzata {
    private Punto[] vertici;
    private int numeroVertici;
    private boolean chiusa;

    public LineaSpezzata(Punto a, Punto b) {
        vertici = new Punto[1000];
        vertici[0] = new Punto(a);
        vertici[1] = new Punto(b);
        numeroVertici = 2;
        chiusa = false;
    }

    public LineaSpezzata(Segmento s) {
        this(s.getP1(), s.getP2());
    }

    public void add(Punto p) {
        if (numeroVertici < vertici.length) {
            vertici[numeroVertici] = new Punto(p);
            numeroVertici++;
        }
    }

    public void cambia() {
        chiusa = !chiusa;
    }

    public Punto getBaricentro() {
        double sommaX = 0, sommaY = 0;
        for (int i = 0; i < numeroVertici; i++) {
            sommaX += vertici[i].getX();
            sommaY += vertici[i].getY();
        }
        return new Punto(sommaX / numeroVertici, sommaY / numeroVertici);
    }

    public void ruotaOrigine(double angolo) {
        for (int i = 0; i < numeroVertici; i++) {
            vertici[i].ruota(angolo);
        }
    }

    public void ruotaBaricentro(double angolo) {
        Punto bar = getBaricentro();
        double ang = Math.toRadians(angolo);
        for (int i = 0; i < numeroVertici; i++) {
            double dx = vertici[i].getX() - bar.getX();
            double dy = vertici[i].getY() - bar.getY();
            double xNew = dx * Math.cos(ang) - dy * Math.sin(ang);
            double yNew = dx * Math.sin(ang) + dy * Math.cos(ang);
            vertici[i].setX(bar.getX() + xNew);
            vertici[i].setY(bar.getY() + yNew);
        }
    }

    public int getNumeroVertici() { return numeroVertici; }
    public boolean isChiusa() { return chiusa; }

    @Override
    public String toString() {
        String s = "Spezzata composta da " + numeroVertici + " vertici\n";
        s += "La spezzata è " + (chiusa ? "chiusa" : "aperta");
        return s;
    }
}

