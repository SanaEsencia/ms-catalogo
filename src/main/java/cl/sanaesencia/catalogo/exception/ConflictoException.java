package cl.sanaesencia.catalogo.exception;

// Se lanza cuando el dato ya existe, por ejemplo una promocion repetida (responde 409)
public class ConflictoException extends RuntimeException {
    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}