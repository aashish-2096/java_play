package dto;

public class TransactionResponse {
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    private String status;
    private String transactionId;

    @Override
    public String toString() {
        return "TransactionResponse{" +
                "status='" + status + '\'' +
                ", transactionId='" + transactionId + '\'' +
                '}';
    }
}
