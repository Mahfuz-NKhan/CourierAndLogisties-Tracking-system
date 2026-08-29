package jsp.courier.trackingsystem.exception;

public class ShipmentNotFoundException
        extends RuntimeException {

    public ShipmentNotFoundException(String message) {
        super(message);
    }
}