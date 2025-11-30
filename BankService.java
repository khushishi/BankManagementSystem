import java.util.HashMap;

public class BankService {
    HashMap<String,Account>accounts=new HashMap<>();
    public Account createAccount(String name,String number){
        Account acc=new Account(name,number);
        accounts.put(number,acc);
        return acc;
    }
    public Account getAccount(String number){
       return accounts.get(number);

    }


}
