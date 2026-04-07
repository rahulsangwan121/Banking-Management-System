import com.account.Account;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class CurrentAccount extends Account{
    private String pin;
    private final double interestRate = 0.04;
    private final double withdrawalLimit=50000;

    //constructor
    public CurrentAccount(String accountNumber, String holderName, String pin) throws IOException {
        super(accountNumber,holderName);
        this.pin=pin;

        File f = new File(holderName+".txt");
        if(f.createNewFile()) System.out.println("account open successfully");
    }

    //abstract method overriding
    @Override
    public void withdraw(double amount) {
        System.out.print("Please Enter PIN : ");
        Scanner sc = new Scanner(System.in);
        if(sc.next().equals(pin)){
            try {
                if(amount>0){
                    if(amount>withdrawalLimit || amount>balance) throw new Exception("\nInvalid Transaction");
                    else {
                        balance-=amount;
                        System.out.println("Amount of "+amount+" is withdrawal successfully!\nYour current balance is : "+balance+"\n");

                        saveTransaction(amount,"Withdraw");
                    }
                } else {
                    System.out.println("\nInvalid Transaction\n");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        else {
            System.out.println("INVALID PIN");
        }

    }

    //interest method
    void addInterest(){
        double interest = balance*interestRate;
        balance+=(balance*interestRate);
        saveTransaction(interest,"Interest");
    }
}

