import java.util.*;
public class Account{
    private String name;
    private String number;
    private double balance;
    public Account(String name,String number){
        this.name=name;
        this.number=number;
        balance=0.0;

    }
    public void deposit(double amount){
        balance=balance+amount;

    }
    public void withdraw(double amount){
        balance-=amount;
    }
    public String getAccount(){
        return number;
    }
    public String getName(){
        return name;
    }
    public double checkBalance(){
        return balance;
    }

    public Account createAccount(){
        HashMap<String,Account>accounts=new HashMap<>();

        Account acc=new Account(name,number);
        accounts.put(number,acc);
        return acc;
    }
}
