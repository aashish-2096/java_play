package service;

import dto.TransactionResponse;
import exceptions.UPIValidationException;
import repository.TransactionRepository;
import repository.UserRepository;

public class TransactionService {

    private TransactionRepository transactionRepository;
    private UserRepository userRepository;
    public TransactionService(TransactionRepository transactionRepository, UserRepository userRepository){
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    public void transactAmount(String sourcePhone, String destinationPhone, double amount){
        String srcAccountNo = this.userRepository.getPrimaryAccountNo(sourcePhone);
        String destAccountNo = this.userRepository.getPrimaryAccountNo(destinationPhone);
        if(srcAccountNo.isEmpty() || destAccountNo.isEmpty()){
            throw new UPIValidationException("User Account Not Found");
        }
        if(amount <= 0){
            throw new UPIValidationException("Invalid Amount Transfer Request");
        }
        TransactionResponse transactionResponse = this.transactionRepository.sendMoney(srcAccountNo, destAccountNo, amount);
        System.out.println("Current TransactionStatus" + transactionResponse.toString());
    }
}
