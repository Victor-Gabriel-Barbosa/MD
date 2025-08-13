public record CPFR(String numero) {
  public CPFR {
    if (numero == null || !numero.matches("\\d{11}")) throw new IllegalArgumentException("CPF deve ter 11 dígitos.");
  }
}