package cl.sanaesencia.catalogo.exception;

// Se lanza cuando los datos no cumplen una regla del catalogo (responde 400)
public class DatosInvalidosException extends RuntimeException {
    public DatosInvalidosException(String mensaje) {
        super(mensaje);
    }
}