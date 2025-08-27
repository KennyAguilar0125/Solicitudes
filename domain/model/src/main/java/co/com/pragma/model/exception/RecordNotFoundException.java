package co.com.pragma.model.exception;

public class RecordNotFoundException extends RuntimeException{

    public RecordNotFoundException(String fieldName, String fieldValue) {
        super("No se encontró el registro en " + fieldName + ": " + fieldValue);
    }
}
