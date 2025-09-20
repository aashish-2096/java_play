package entity;

import java.util.Comparator;
import java.util.Date;

public class Transactions {
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    private String transactionId;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private Constants.TransactionStatus status;
    private Date startTime;
    private Date endTime;
    private String statusMessage;

    public Constants.TransactionStatus getPspCreditStatus() {
        return pspCreditStatus;
    }

    public void setPspCreditStatus(Constants.TransactionStatus pspCreditStatus) {
        this.pspCreditStatus = pspCreditStatus;
    }

    public Constants.TransactionStatus getPspDebitStatus() {
        return pspDebitStatus;
    }

    public void setPspDebitStatus(Constants.TransactionStatus pspDebitStatus) {
        this.pspDebitStatus = pspDebitStatus;
    }

    private Constants.TransactionStatus pspCreditStatus;
    private Constants.TransactionStatus pspDebitStatus;

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    private String transactionType;
    public String getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(String fromAccount) {
        this.fromAccount = fromAccount;
    }

    public String getToAccount() {
        return toAccount;
    }

    public void setToAccount(String toAccount) {
        this.toAccount = toAccount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Constants.TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(Constants.TransactionStatus status) {
        this.status = status;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }


    @Override
    public String toString() {
        return "Transactions{" +
                "transactionId='" + transactionId + '\'' +
                ", fromAccount='" + fromAccount + '\'' +
                ", toAccount='" + toAccount + '\'' +
                ", amount=" + amount +
                ", status=" + status +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", statusMessage='" + statusMessage + '\'' +
                ", pspCreditStatus=" + pspCreditStatus +
                ", pspDebitStatus=" + pspDebitStatus +
                ", transactionType='" + transactionType + '\'' +
                '}';
    }
}
