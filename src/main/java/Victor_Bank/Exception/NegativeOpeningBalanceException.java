package Victor_Bank.Exception;

public class NegativeOpeningBalanceException extends RuntimeException {
    public NegativeOpeningBalanceException(String message) {
        super(message);
    }
}
