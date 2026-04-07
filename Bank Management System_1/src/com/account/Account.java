package com.account;
import java.io.*;

public abstract class Account {
    public static final String BankName="Genus Bank of India";
    private String accountNumber;
    private String holderName;
    protected double balance;
    protected abstract void withdraw(double amount);

    //constructor
    public Account(String accountNumber, String holderName){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
    }

    //getter method for account number
    public String getAccountNumber(){
        return accountNumber;
    }

    //getter method for holder name
    public String getHolderName(){
        return holderName;
    }

    //deposit method
    public void deposit(double amount){
        try{
            if(amount<=0) throw new Exception("deposit amount must be above zero!");
            else {
                balance+=amount;
                System.out.println(amount+" deposited successfully in your bank account.\nCurrent balance : "+balance+"\n");

                saveTransaction(amount,"Deposit");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //method for printing details account holder
    public void displayDetails(){
        System.out.println("\n"+BankName+"\nAccount Number : "+getAccountNumber()+"\nHolder Name : "+getHolderName()+"\n");
    }


    //Account statement getter method
    public void getAccountStatement(){
        displayDetails();
        try(BufferedReader br = new BufferedReader(new FileReader(holderName+".txt"))){
            while (br.ready()){
                System.out.println(br.readLine());
            }
        }catch (IOException i){
            System.out.println(i.getMessage());
        }
    }

    //transaction saver method
    protected void saveTransaction(double amount, String typeOfTransaction){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(getHolderName()+".txt",true))){
            bw.write(typeOfTransaction+" : "+amount+"     Current Balance : "+balance+"\n");
        } catch (IOException i){
            System.out.println(i.getMessage());
        }
    }
}
