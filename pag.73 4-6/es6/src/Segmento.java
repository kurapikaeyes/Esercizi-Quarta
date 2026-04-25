public class Segmento {
    private Punto p1;
    private Punto p2;

    public Segmento(Punto p1, Punto p2) {
        this.p1 = new Punto(p1);
        this.p2 = new Punto(p2);
    }

    public Segmento(Segmento altro) {
        this.p1 = new Punto(altro.p1);
        this.p2 = new Punto(altro.p2);
    }

    public boolean equals(Segmento altro) {
        return (p1.getX() == altro.p1.getX() && p1.getY() == altro.p1.getY() &&
                p2.getX() == altro.p2.getX() && p2.getY() == altro.p2.getY());
    }

    public void ruotaOrigine(double angolo) {
        p1.ruota(angolo);
        p2.ruota(angolo);
    }

    public void ruotaEstremo(double angolo, int estremo) {
        if (estremo != 1 && estremo != 2) return;
        Punto centro = (estremo == 1) ? p1 : p2;
        double dx, dy;

        if (estremo == 1) {
            dx = p2.getX() - centro.getX();
            dy = p2.getY() - centro.getY();
            double ang = Math.toRadians(angolo);
            double xNew = dx * Math.cos(ang) - dy * Math.sin(ang);
            double yNew = dx * Math.sin(ang) + dy * Math.cos(ang);
            p2.setX(centro.getX() + xNew);
            p2.setY(centro.getY() + yNew);
        } else {
            dx = p1.getX() - centro.getX();
            dy = p1.getY() - centro.getY();
            double ang = Math.toRadians(angolo);
            double xNew = dx * Math.cos(ang) - dy * Math.sin(ang);
            double yNew = dx * Math.sin(ang) + dy * Math.cos(ang);
            p1.setX(centro.getX() + xNew);
            p1.setY(centro.getY() + yNew);
        }
    }

    public boolean interseca(Segmento altro) {
        double x1 = p1.getX(), y1 = p1.getY();
        double x2 = p2.getX(), y2 = p2.getY();
        double x3 = altro.p1.getX(), y3 = altro.p1.getY();
        double x4 = altro.p2.getX(), y4 = altro.p2.getY();

        double denom = (y4 - y3)*(x2 - x1) - (x4 - x3)*(y2 - y1);
        if (denom == 0) return false;

        double ua = ((x4 - x3)*(y1 - y3) - (y4 - y3)*(x1 - x3)) / denom;
        double ub = ((x2 - x1)*(y1 - y3) - (y2 - y1)*(x1 - x3)) / denom;

        return (ua >= 0 && ua <= 1 && ub >= 0 && ub <= 1);
    }

    public Punto getP1() { return p1; }
    public Punto getP2() { return p2; }

    @Override
    public String toString() {
        return "{" + p1.toString() + ", " + p2.toString() + "}";
    }
}

