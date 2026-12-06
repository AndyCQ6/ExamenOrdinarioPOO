package objeto;

public class CapacidadExcedidaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
