package Problem5;

class Car{
    String owner;
    String brandName;
    String serialNo;
    int speed;
    int fuel;

    Car(){
        owner = "Unknown";
        brandName = "Unknown";
        serialNo = "Unknown";
        speed = 0;
        fuel = 0;
    }

    Car(String owner, String brandName, String serialNo, int fuel){
        this.owner = owner;
        this.brandName = brandName;
        this.serialNo = serialNo;
        this.fuel = fuel;
    }

    void startCar(){
        speed = 5;
        fuel--;
        System.out.println("Car has been started");
    }
    void stopCar(){
        speed = 0;
        System.out.println("Car has been stopped");
    }
    void checkFuel(){
        System.out.println("Current fuel: " + fuel);
    }
}

public class Problem5_1 {
public static void main(String[] args) {
Car c1 = new Car("Mehedi", "Toyota", "102ABC", 50);
c1.startCar();
c1.checkFuel();
}   
}
