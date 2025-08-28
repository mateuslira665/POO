public class Quarto { 
    private final  int  numero;
    private boolean reservado;
    public Quarto(int numero) {
        this.numero = numero;
        this.reservado = false;
    }
    public boolean isReservado() {
        return reservado;
    }
    public void resevar() {
        this.reservado = true;
    }
    public void liberar() {
        this.reservado = false;
    }
    public int getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return  "Quarto " + numero + (reservado ? " (Reservado) " : "(Livre)");
    }
}
