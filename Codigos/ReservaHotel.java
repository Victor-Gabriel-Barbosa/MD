import java.util.UUID;

public final class ReservaHotel {
  private final UUID identidade;
  private final String cliente;
  private final String quarto;
  private final String dataReserva;

  public ReservaHotel(String cliente, String quarto, String dataReserva) {
    this.cliente = cliente;
    this.quarto = quarto;
    this.dataReserva = dataReserva;
    this.identidade = UUID.randomUUID();
  }

  public UUID getIdentidade() {
    return identidade;
  }
  
  public String getCliente() {
    return cliente;
  }

  public String getQuarto() {
    return quarto;
  }

  public String getDataReserva() {
    return dataReserva;
  }
}
