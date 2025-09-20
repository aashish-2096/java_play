package entity;

public class Bank {
    public Bank(String bankName, boolean serverActive) {
        this.bankName = bankName;
        this.serverActive = serverActive;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public boolean isServerActive() {
        return serverActive;
    }

    public void setServerActive(boolean serverActive) {
        this.serverActive = serverActive;
    }
    private String bankName;
    private boolean serverActive;

    @Override
    public String toString() {
        return "Bank{" +
                "bankName='" + bankName + '\'' +
                ", serverActive=" + serverActive +
                '}';
    }
}
