import com.account.Account;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class SavingAccount extends Account {
    private String pin ;
    private final double interestRate = 0.04;
    private final double minBalance=500;

    //constructor
    public SavingAccount(String accountNumber, String holderName,String pin) throws IOException {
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
                if(amount>0) {
                    if (balance - amount < minBalance)
                        throw new Exception("\nInvalid Transaction!\nPlease check your account balance\nThank you:)");
                    else {
                        balance -= amount;
                        System.out.println("Amount of " + amount + " is withdrawal successfully!\nYour current balance is : " + balance);

                        saveTransaction(amount,"Withdraw");
                    }
                } else {
                    System.out.println("\nInvalid Transaction");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("INVALID PIN !!");
        }
    }

    //interest method
    void addInterest(){
        double interest = balance*interestRate;
        balance+=(balance*interestRate);
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(getHolderName()+".txt",true))){
            bw.write("Interest : "+interest+"     Current Balance : "+balance+"\n");
        } catch (IOException i){
            System.out.println(i.getMessage());
        }
    }
}

