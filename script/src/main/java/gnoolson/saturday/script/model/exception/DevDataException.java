package gnoolson.saturday.script.model.exception;

public class DevDataException extends RuntimeException {

    public DevDataException() {
        super();
    }

    public DevDataException(String message) {
        super(message);
    }

    public DevDataException(String message, Throwable cause) {
        super(message, cause);
    }

    public DevDataException(Throwable cause) {
        super(cause);
    }

    protected DevDataException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

}
