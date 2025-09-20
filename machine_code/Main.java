import repository.BankRepository;
import repository.TransactionRepository;
import repository.UserBankAccountRepository;
import repository.UserRepository;
import service.TransactionService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");
        BankRepository bankRepository = new BankRepository();
        UserRepository userRepository = new UserRepository();
        UserBankAccountRepository userBankAccountRepository = new UserBankAccountRepository(userRepository, bankRepository);
        TransactionRepository transactionRepository = new TransactionRepository(userBankAccountRepository, userRepository);
        bankRepository.registerBank("SBI", true);
        bankRepository.registerBank("HDFC",true);
        bankRepository.registerBank("ICICI", false);
        userRepository.addUser("Aman","9838393401");
        userRepository.addUser("Jim","900000000");
        bankRepository.printBankDetails();
        userBankAccountRepository.addUserAccount("9838393401", "SBI", 4000);
        userBankAccountRepository.addUserAccount("900000000", "HDFC", 2000);
        userBankAccountRepository.printUserAccountIndo();
        userRepository.printAllUsers();

        TransactionService transactionService = new TransactionService(transactionRepository, userRepository);
        transactionService.transactAmount("9838393401", "900000000", 2000);
        transactionRepository.printTransactions();
        userBankAccountRepository.printUserAccountIndo();

    }

}