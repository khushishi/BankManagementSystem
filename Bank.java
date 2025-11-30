import javax.swing.*;
public class Bank {
    BankService bank=new BankService();
    public Bank(){
    
        JFrame frame=new JFrame();
        frame.setTitle("Bank Management System");
        frame.setSize(500,300);
        JButton createbtn=new JButton("Create Account");
        JButton depositbtn=new JButton("Deposit");
        JButton withdrawbtn=new JButton("Withdraw");
        JButton checkBalancebtn=new JButton("Check Balance");
        
        
        createbtn.setBounds(100,30,200,30);
        depositbtn.setBounds(100,70,200,30);
        withdrawbtn.setBounds(100,110,200,30);
        checkBalancebtn.setBounds(100,150,200,30);
        frame.setLayout(null);
        frame.add(createbtn);
        frame.repaint();
        frame.add(depositbtn);
        frame.repaint();
        frame.add(withdrawbtn);
        frame.repaint();
        frame.add(checkBalancebtn);
        frame.repaint();
        createbtn.addActionListener(e->createAccount());
        depositbtn.addActionListener(e->deposit());
        withdrawbtn.addActionListener(e->withdraw());
        checkBalancebtn.addActionListener(e->checkBalance());
        frame.setVisible(true);



        

    }
    private void createAccount(){
        String name=JOptionPane.showInputDialog("Enter name");
        String number=JOptionPane.showInputDialog("Enter account number");
        bank.createAccount(name,number);
        JOptionPane.showMessageDialog(null,"Account created!");
    }
    private void deposit(){
        String number=JOptionPane.showInputDialog("Enter account number");
    
        Account acc=bank.getAccount(number);
        Double amount=Double.parseDouble(JOptionPane.showInputDialog("Enter the amount"));
        if(acc==null){
            JOptionPane.showMessageDialog(null,"Account not exist!");
            return;

        }
        acc.deposit(amount);
        JOptionPane.showMessageDialog(null,"Amount deposited!");
    }
    private void withdraw(){
        String number=JOptionPane.showInputDialog("Enter account number");
        Account acc=bank.getAccount(number);
        Double amount=Double.parseDouble(JOptionPane.showInputDialog("Enter the amount"));
        if(acc.checkBalance()<amount){
            JOptionPane.showMessageDialog(null,"Low Balance!");

        }
        acc.withdraw(amount);
        JOptionPane.showMessageDialog(null,"Amount is withdrawn!");
    }
    private void checkBalance(){
        String number=JOptionPane.showInputDialog("Enter account number");
        Account acc=bank.getAccount(number);
        if(acc==null){
            JOptionPane.showMessageDialog(null,"account not exist!");
        }
        JOptionPane.showMessageDialog(null,"Balance: " + acc.checkBalance());
    }

}
class Main{
    public static void main(String args[]){
        new Bank();
    }
}
