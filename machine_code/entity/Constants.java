package entity;

public class Constants {
    public enum TransactionStatus {
        INITAITED, IN_PROGRESS, DONE, FAILED, PSP_PENDING
    }

    public enum TRANSACTION_TYPE {
        DEBIT, CREDIT
    }

    public enum OverallStatus {
        IN_PROGRESS, DONE, PENDING
    }
}
