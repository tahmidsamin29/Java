class wallet{
    private int balance=1000;
    private static int idCounter=0;
    
    private final int id;

    public wallet(){
        this(0);
    }

    public wallet(int balance){
        this.balance=balance;
        this.id=++idCounter;
    }
    

    public void deposit(int amount){
        balance=balance+amount;
    }
    public void withdraw(int amount){
        balance=balance-amount;
    }

     public int getBalance(){
        return balance;
    }

    public int getId(){
        return id;
    }
}

class wallet4{
    private double balance;
    String mode="Unknown";
    private static int idCounter=0;
    
    private final int id;

    public wallet4(){
        this(0);
    }

    public wallet4(double balance){
        this.balance=balance;
        this.id=++idCounter;

    }
    

    public void deposit(double amount){
        balance=balance+amount;
    }
    public void withdraw(double amount){
        balance=balance-amount;
    }

    public void withdraw(double amount, String mode){
        balance=balance-amount;
        this.mode=mode;
    }

     public double getBalance(){
        return balance;
    }

    public double getId(){
        return id;
    }
}

public class task2 {
 public void main(String[] args) {
    wallet w1= new wallet();

    w1.deposit(1000);

    System.out.println(w1.getBalance());
    System.out.println(w1.getId());

    wallet4 ww1= new wallet4(2000.0);

    ww1.withdraw(100.0, "ONLINE");

    System.out.println(ww1.mode);
 


    
    
 }   
}
