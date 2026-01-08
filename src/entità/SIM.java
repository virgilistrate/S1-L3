package entità;

public class SIM {

    // Attributi di istanza
    private String numeroTelefono;
    private double credito;
    private Chiamata[] ultimeChiamate;

    // Costruttore
    public SIM(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
        this.credito = 0.0;
        this.ultimeChiamate = new Chiamata[5];
    }

    // Metodi di istanza
    public void stampaDatiSIM() {
        System.out.println("Numero di telefono: " + numeroTelefono);
        System.out.println("Credito disponibile: " + credito + " €");
        System.out.println("Ultime chiamate:");

        for (int i = 0; i < ultimeChiamate.length; i++) {
            if (ultimeChiamate[i] != null)
                System.out.println(ultimeChiamate[i]);
            else
                System.out.println("Nessuna chiamata");
        }
    }

    // Getter & Setter
    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public double getCredito() {
        return credito;
    }

    public void setCredito(double credito) {
        this.credito = credito;
    }

    public Chiamata[] getUltimeChiamate() {
        return ultimeChiamate;
    }
}
