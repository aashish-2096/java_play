package repository;

import entity.User;
import exceptions.UPIValidationException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {
    private Map<String,User> allUserInfo = new ConcurrentHashMap<>();
    public void addUser(String name, String phoneNo){
       if(isRegisteredUser(phoneNo)){
           throw new UPIValidationException("Already Registered Phone Number");
       }
       this.allUserInfo.put(phoneNo, new User(name, phoneNo));
    }

    public boolean isRegisteredUser(String phoneNumber){
        return this.allUserInfo.containsKey(phoneNumber);
    }

    public void addUserAccount(String phoneNumber, String accountNumber) {
        if (isRegisteredUser(phoneNumber)) {
            User user = this.allUserInfo.get(phoneNumber);
            user.getAccounts().add(accountNumber);
            if (!user.getAccounts().isEmpty()) {
                user.setActive(true);
            }
            if(user.getAccounts().size() == 1){
                user.setPrimaryAccount(accountNumber);
            }
            this.allUserInfo.put(phoneNumber, user);
        }
    }
    public void removeUserAccount(String phoneNumber, String accountNumber){
        if (isRegisteredUser(phoneNumber)) {
            User user = this.allUserInfo.get(phoneNumber);
            user.getAccounts().remove(accountNumber);
            if (user.getAccounts().isEmpty()) {
                user.setActive(false);
            }
            this.allUserInfo.put(phoneNumber, user);
        }
    }

    public List<String> getAllUserAccount(String phoneNumber){
        if (isRegisteredUser(phoneNumber)) {
            User user = this.allUserInfo.get(phoneNumber);
            return new ArrayList<>(user.getAccounts());
        }
        return List.of();
    }

    public void printAllUsers(){
        this.allUserInfo.forEach((s, bank) -> {
            System.out.println("UserPhoneNo"+s);
            System.out.println("UserDetails"+bank.toString());
        });
    }

    public String getPrimaryAccountNo(String phoneNumber){
        if(isRegisteredUser(phoneNumber)){
            return this.allUserInfo.get(phoneNumber).getPrimaryAccount();
        }
        return "";
    }
}
