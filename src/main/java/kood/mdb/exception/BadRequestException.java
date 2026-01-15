package kood.mdb.exception;

/**
 * Thrown when request data is invalid or business rules are violated.
 */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }

}
