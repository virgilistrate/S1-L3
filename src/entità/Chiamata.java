package entità;

public class Chiamata {

    // Attributi di istanza
    private int durataMinuti;
    private String numeroChiamato;

    // Costruttore
    public Chiamata(int durataMinuti, String numeroChiamato) {
        this.durataMinuti = durataMinuti;
        this.numeroChiamato = numeroChiamato;
    }

    // Getter & Setter
    public int getDurataMinuti() {
        return durataMinuti;
    }

    public void setDurataMinuti(int durataMinuti) {
        this.durataMinuti = durataMinuti;
    }

    public String getNumeroChiamato() {
        return numeroChiamato;
    }

    public void setNumeroChiamato(String numeroChiamato) {
        this.numeroChiamato = numeroChiamato;
    }

    @Override
    public String toString() {
        return "Chiamata{" +
                "durataMinuti=" + durataMinuti +
                ", numeroChiamato='" + numeroChiamato + '\'' +
                '}';
    }
}

