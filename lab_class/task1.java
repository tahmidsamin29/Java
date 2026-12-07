

public class task1 {
    public static void main(String[] args) {
        int balance_1=500;
        int balance_2=100;

        balance_1=deposit(500,100);
        System.out.println(balance_1);
    }

    static int deposit(int balance, int amount){
    return balance+amount;
}

    static int withdraw(int balance, int amount){
    return balance-amount;
}
}
