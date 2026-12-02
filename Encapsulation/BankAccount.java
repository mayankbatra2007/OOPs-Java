package Encapsulation;

public class BankAccount {
    private int balance = 5000;

    public int getBalance(){
        return balance;
    }
    public void setBalance(int amount){
        if(amount >= 0){
            balance = amount;
        }
        else{
            System.out.println("Invalid amount");
        }
    }
}
