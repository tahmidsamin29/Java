
    class wallet{
        static int balance;

                {
            balance=500;
            System.out.println("Block ran"+" "+balance);
        }


        static{
            balance=600;
            System.out.println("Static block ran"+" "+balance);
        }
        static{
            balance=70000;
            System.out.println("Static block ran"+" "+balance);
        }


        wallet(){
            
           balance=900;
           System.out.println("Constructor block ran"+" "+balance);
        }

    }   

public class Demo {

    public static void main(String[] args) {
        wallet w1= new wallet();
        wallet w2=new wallet();

        System.out.println(w1.balance);
        System.out.println(w2.balance);
        
    }
}
