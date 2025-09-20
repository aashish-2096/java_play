package exceptions;

public class TransactionPendingExceptioin extends RuntimeException {
    public TransactionPendingExceptioin(String message){
        super(message);
    }
}
