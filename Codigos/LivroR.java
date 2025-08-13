import java.util.UUID;

public record LivroR(String titulo, String autor, UUID ISBN) {
  public LivroR(String titulo, String autor) {
    this(titulo, autor, UUID.randomUUID());
  }
  
  public LivroR {
    if (titulo == null || titulo.trim().isEmpty()) throw new IllegalArgumentException("Título não pode ser vazio.");
    if (autor == null || autor.trim().isEmpty()) throw new IllegalArgumentException("Autor não pode ser vazio.");
    if (ISBN == null) throw new IllegalArgumentException("ISBN não pode ser nulo.");
  }
}