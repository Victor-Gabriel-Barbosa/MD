
import java.util.UUID;

public final class Livro {
  private final String titulo;
  private final String autor;
  private final UUID ISBN;

  public Livro(String titulo, String autor) {
    this.titulo = titulo;
    this.autor = autor;
    this.ISBN = UUID.randomUUID();
  }

  public String getTitulo() {
    return titulo;
  }

  public String getAutor() {
    return autor;
  }

  public String getISBN() {
    return ISBN.toString();
  }

  public String getCitacao() {
    return String.format("%s - %s (ISBN: %s)", getTitulo(), getAutor(), getISBN());
  }
}
