public final class CPF {
  private final String CPF;

  public CPF(String CPF) {
    if (CPF == null || !CPF.matches("\\d{11}")) {
      throw new IllegalArgumentException("CPF deve ter 11 dígitos.");
    }
    this.CPF = CPF;
  }

  public String getCPF() {
    return CPF;
  }
}