
public class Hotel {
    private Quarto[] quartos;

    public Hotel(int totalQuartos) {
        quartos = new Quarto[totalQuartos];
        for (int i = 0; i < totalQuartos; i++) {
            quartos[i] = new Quarto(i + 1);
        }
    }

    public void resevar(int numero) {
        if (numero > 0 && numero <= quartos.length) {
            Quarto q = quartos[numero - 1];
            if (!q.isReservado()) {
                q.resevar();
                System.out.println("Quarto " + numero + " Reservado com Sucesso. ");
            } else {
                System.out.println("Quarto " + numero + " Já está Reservado.");
            } 

        } else {
            System.out.println(" Número do Quarto Inválido ");
        }
    }

    public void liberar(int numero) {
        if (numero > 0 && numero <= quartos.length) {
            Quarto q = quartos[numero - 1];
            if (q.isReservado()) {
                q.liberar();
                System.out.println("Quarto: " + numero + " Liberado com Sucesso ");
            } else {
                System.out.println("Quarto: " + numero + " Já está Disponível. ");
            }
        } else {
            System.out.println("Número do Quarto Inválido");
        }
    }

    public void listarQuartos() {
        for (Quarto quarto : quartos) {
            System.out.println(
                    "Quarto " + quarto.getNumero() + " - " + (quarto.isReservado() ? " Reservado " : " Disponível "));
        }
    }
}