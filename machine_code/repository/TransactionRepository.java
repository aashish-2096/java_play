package repository;

import dto.TransactionResponse;
import entity.Constants;
import entity.Transactions;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class TransactionRepository {
    private List<Transactions> allTransactions = new ArrayList<>();
    private UserBankAccountRepository userBankAccountRepository;
    private UserRepository userRepository;

    public TransactionRepository(UserBankAccountRepository userBankAccountRepository, UserRepository userRepository){
        this.userBankAccountRepository = userBankAccountRepository;
        this.userRepository = userRepository;
    }
    public TransactionResponse sendMoney(String sourceAccount, String destinationAccount, double amount){
        TransactionResponse transactionResponse =  new TransactionResponse();
        transactionResponse.setStatus(Constants.TransactionStatus.IN_PROGRESS.toString());
        try {
            boolean sourceValidation = this.userBankAccountRepository.isEligibleForTransaction(sourceAccount);
            boolean destinationValidation = this.userBankAccountRepository.isEligibleForTransaction(destinationAccount);
            boolean isBalanceSufficient = this.userBankAccountRepository.hasSufficientBalance(sourceAccount, amount);
            Transactions transactions = new Transactions();
            transactions.setAmount(amount);
            transactions.setFromAccount(sourceAccount);
            transactions.setToAccount(destinationAccount);
            transactions.setStartTime(new Date());
            transactions.setTransactionId(String.valueOf(UUID.randomUUID()));
            if (sourceValidation && destinationValidation && isBalanceSufficient) {
                Constants.TransactionStatus debitStatus = this.userBankAccountRepository.transact(sourceAccount, amount, Constants.TRANSACTION_TYPE.DEBIT);
                Constants.TransactionStatus creditStatus = this.userBankAccountRepository.transact(destinationAccount, amount, Constants.TRANSACTION_TYPE.CREDIT);
                if (debitStatus.equals(Constants.TransactionStatus.DONE) && creditStatus.equals(Constants.TransactionStatus.DONE)) {
                    transactions.setEndTime(new Date());
                    transactionResponse.setStatus(Constants.TransactionStatus.DONE.toString());
                }
                transactions.setPspCreditStatus(creditStatus);
                transactions.setPspDebitStatus(debitStatus);
                this.allTransactions.add(transactions);
            } else {
                System.out.println("Validation Failed Transaction Aborted");
            }
        }
        catch (Exception ex){
            transactionResponse.setStatus(Constants.TransactionStatus.FAILED.toString());
        }
        return  transactionResponse;
    }

    public List<Transactions> getAllTransactionHistory(String phoneNumber){
        List<String> getAllAccountNo = this.userRepository.getAllUserAccount(phoneNumber);
        if(getAllAccountNo.isEmpty()){
            return new ArrayList<>();
        }
        return this.allTransactions.stream().filter( transactions -> getAllAccountNo.contains(transactions.getFromAccount())
                || getAllAccountNo.contains(transactions.getToAccount())).collect(Collectors.toList());
    }

    public void printTransactions(){
        this.allTransactions.forEach((tr) -> {
            System.out.println("Transactions:"+tr.toString());
        });
    }

}
