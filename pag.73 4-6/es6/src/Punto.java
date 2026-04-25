public class Punto {
    private double x;
    private double y;

    // Costruttore vuoto
    public Punto() {
        this.x = 0.0;
        this.y = 0.0;
    }

    // Costruttore con parametri
    public Punto(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Costruttore di copia
    public Punto(Punto altro) {
        this.x = altro.x;
        this.y = altro.y;
    }

    public double distanza(Punto altro) {
        double dx = this.x - altro.x;
        double dy = this.y - altro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public Punto puntoMedio(Punto altro) {
        double mx = (this.x + altro.x) / 2.0;
        double my = (this.y + altro.y) / 2.0;
        return new Punto(mx, my);
    }

    public void ruota(double angoloGradi) {
        double angolo = Math.toRadians(angoloGradi);
        double xNew = x * Math.cos(angolo) - y * Math.sin(angolo);
        double yNew = x * Math.sin(angolo) + y * Math.cos(angolo);
        x = xNew;
        y = yNew;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    @Override
    public String toString() {
        return "(" + String.format("%.2f", x) + ", " + String.format("%.2f", y) + ")";
    }
}
