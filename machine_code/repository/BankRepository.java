package repository;

import entity.Bank;
import exceptions.UPIValidationException;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BankRepository {
    /**
     * Assuming Bank Names to be unique, Not considering branches within a same bank.
     */
    private Map<String, Bank> allBankInfo = new ConcurrentHashMap<>();

    public void registerBank(String name, boolean active){
        if(this.allBankInfo.containsKey(name)){
            throw new UPIValidationException("Already Registered Bank");
        }
        this.allBankInfo.put(name, new Bank(name, active));
    }

    public boolean isBankActive(String bankName){
        if(isRegisteredBank(bankName)){
            return this.allBankInfo.get(bankName).isServerActive();
        }
        throw new UPIValidationException("Bank is Not Registered");
    }

    public boolean isRegisteredBank(String bankName){
        return this.allBankInfo.containsKey(bankName);
    }

    public void markBankOffline(String bankName){
        if(isRegisteredBank(bankName)){
             this.allBankInfo.get(bankName).setServerActive(false);
        }
        throw new UPIValidationException("Bank is Not Registered");
    }

    public void printBankDetails(){
        this.allBankInfo.forEach((s, bank) -> {
            System.out.println("BankName"+s);
            System.out.println("BankDetails"+bank.toString());
        });
    }

}
