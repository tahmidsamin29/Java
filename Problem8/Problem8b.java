package Problem8;

class Restaurant{
    public double tax = 0.1;

    public void calculateTotalBill(double foodPrice){
        double totalBill = foodPrice + foodPrice * this.tax;
        System.out.println("Total Bill: " + totalBill);
    }
    public void estimateDeliveryTime(){
        System.out.println("Estimated time: 40 minutes");
    }
}

class FastFoodRestaurant extends Restaurant{
    public double tax = 0.15;

     public void calculateTotalBill(double foodPrice){
        double totalBill = foodPrice + foodPrice * this.tax;
        System.out.println("Total Bill: " + totalBill);
    }

    public void estimateDeliveryTime(){
        System.out.println("Estimated time: 20 minutes");
    }
}

class FineDiningRestaurant extends Restaurant{

    public void estimateDeliveryTime(){
        System.out.println("Estimated time: 60 minutes");
    }
}

public class Problem8b {
    public static void main(String[] args) {
        FastFoodRestaurant Takeout = new FastFoodRestaurant();
        Takeout.calculateTotalBill(100.0);
        FineDiningRestaurant Italiano = new FineDiningRestaurant();
        Italiano.calculateTotalBill(100.0);
    }
}
