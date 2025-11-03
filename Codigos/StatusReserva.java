public enum StatusReserva {
  PENDENTE("Reserva criada, aguardando confirmação"),
  CONFIRMADA("Reserva confirmada e paga"),
  CANCELADA("Reserva cancelada pelo cliente"),
  EXPIRADA("Reserva expirou por falta de pagamento"),
  CHECK_IN_REALIZADO("Check-in realizado"),
  EMBARQUE("Passageiro embarcou"),
  NO_SHOW("Passageiro não compareceu");

  private final String descricao;

  StatusReserva(String descricao) {
    this.descricao = descricao;
  }

  public String getDescricao() {
    return descricao;
  }

  public boolean podeSerCancelada() {
    return this == PENDENTE || this == CONFIRMADA;
  }

  public boolean podeRealizarCheckIn() {
    return this == CONFIRMADA;
  }

  public boolean isAtiva() {
    return this == PENDENTE || this == CONFIRMADA || this == CHECK_IN_REALIZADO;
  }
}