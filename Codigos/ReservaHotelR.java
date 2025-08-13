import java.util.UUID;

public record ReservaHotelR(UUID ISBN, String cliente, String quarto, String dataReserva) {
  public ReservaHotelR(UUID ISBN, String cliente, String quarto, String dataReserva) {
    this.ISBN = ISBN;
    this.cliente = cliente;
    this.quarto = quarto;
    this.dataReserva = dataReserva;
  }
}
