public class Rettangolo {
    private double altezza;
    private double larghezza;

    public Rettangolo(double altezza, double larghezza) {
        this.altezza = altezza;
        this.larghezza = larghezza;
    }

    public double calcolaPerimetro() {
        return 2 * (altezza + larghezza);
    }

    public double calcolaArea() {
        return altezza * larghezza;
    }

    public static void stampaRettangolo(Rettangolo rettangolo) {
        System.out.println("Area: " + rettangolo.calcolaArea() + ", Perimetro: " + rettangolo.calcolaPerimetro());
    }

    public static void stampaDueRettangoli(Rettangolo rettangolo1, Rettangolo rettangolo2) {
        System.out.println("Rettangolo 1 - Area: " + rettangolo1.calcolaArea() + ", Perimetro: " + rettangolo1.calcolaPerimetro());
        System.out.println("Rettangolo 2 - Area: " + rettangolo2.calcolaArea() + ", Perimetro: " + rettangolo2.calcolaPerimetro());
    }

    public static void main(String[] args) {
        Rettangolo r1 = new Rettangolo(5, 3);
        Rettangolo r2 = new Rettangolo(7, 4);

        stampaRettangolo(r1);
        stampaRettangolo(r2);

        stampaDueRettangoli(r1, r2);
    }
}
