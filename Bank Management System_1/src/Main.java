import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        SavingAccount amit = new SavingAccount("329422010002348","Amit Jain","1057");
        CurrentAccount kuldeep = new CurrentAccount("327465902874613","Kuldeep Singh","2209");
        amit.deposit(10000);
        amit.withdraw(390);
        kuldeep.deposit(3759);
        kuldeep.withdraw(759);
        amit.addInterest();
        kuldeep.addInterest();
    }
}