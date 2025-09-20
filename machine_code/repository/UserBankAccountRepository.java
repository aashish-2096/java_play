package repository;

import entity.Constants;
import entity.Transactions;
import entity.UserBankAccount;
import exceptions.TransactionPendingExceptioin;
import exceptions.UPIValidationException;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class UserBankAccountRepository {
    private UserRepository userRepository;
    private BankRepository bankRepository;

    private Map<String, UserBankAccount> userBankAccountMap = new ConcurrentHashMap<>();

    public UserBankAccountRepository(UserRepository userRepository, BankRepository bankRepository) {
        this.bankRepository = bankRepository;
        this.userRepository = userRepository;
    }

    public boolean addUserAccount(String phoneNumber, String bankName, double balance) {
        if (!userRepository.isRegisteredUser(phoneNumber)) {
            throw new UPIValidationException("User is not Registered");
        }
        if (!bankRepository.isRegisteredBank(bankName)) {
            throw new UPIValidationException("Bank is not Registered");
        }
        /**
         * Assuming One User Bank Account only supports one phone number to be registered.
         * Which just eliminates the case of one user account mapping to multiple bank accounts.
         */
        String userAccountNo = "ACC-" + phoneNumber + "-" +  bankName;
        if (userBankAccountMap.containsKey(userAccountNo)) {
            throw new UPIValidationException("Already Registered Bank Account");
        }
        try {
            this.userBankAccountMap.put(userAccountNo, new UserBankAccount(userAccountNo, bankName, balance));
            userRepository.addUserAccount(phoneNumber, userAccountNo);
        } catch (Exception ex) {
            System.out.println("Exception in adding Account" + ex.getMessage());
        }
        return true;
    }

    public synchronized Constants.TransactionStatus transact(String accountNumber, double amount, Constants.TRANSACTION_TYPE type) {
        try {
            UserBankAccount userBankAccount = this.userBankAccountMap.get(accountNumber);
            double effectiveAmount = userBankAccount.getBalance();
            switch (type) {
                case Constants.TRANSACTION_TYPE.CREDIT -> effectiveAmount = effectiveAmount + amount;
                case Constants.TRANSACTION_TYPE.DEBIT -> effectiveAmount = effectiveAmount - amount;
            }
            userBankAccount.setBalance(effectiveAmount);
            this.userBankAccountMap.put(accountNumber, userBankAccount);
        }
        catch (TransactionPendingExceptioin ex){
            return Constants.TransactionStatus.PSP_PENDING;
        }
        catch (Exception ex) {
            return Constants.TransactionStatus.FAILED;
        }
        return Constants.TransactionStatus.DONE;
    }

    public boolean isEligibleForTransaction(String accountNumber) {
        // bank Check, account Active Check/ balance Check
        if (this.userBankAccountMap.containsKey(accountNumber)) {
            UserBankAccount userAccountInfo = this.userBankAccountMap.get(accountNumber);
            String bankName = userAccountInfo.getBankName();
            return this.bankRepository.isBankActive(bankName) && userAccountInfo.isActive();
        }
        return false;
    }

    public boolean hasSufficientBalance(String accountNumber, double debitAmount){
        if (this.userBankAccountMap.containsKey(accountNumber)) {
            UserBankAccount userAccountInfo = this.userBankAccountMap.get(accountNumber);
            return userAccountInfo.getBalance() >= debitAmount;
        }
        return false;
    }

    public void printUserAccountIndo(){
        this.userBankAccountMap.forEach((s, accountBal) -> {
            System.out.println("UserAccountNo"+s);
            System.out.println("BalanceInfo"+ accountBal.toString());
        });
    }


}
