package Problem9;

import java.util.ArrayList;

class Product{
int id;
String productName;
int pricePerUnit;

public void setId(int id){
    this.id = id;
}

public void setProductName(String prodcutName){
    this.productName = prodcutName;
}

public void setPricePerUnit(int pricePerUnit){
    this.pricePerUnit = pricePerUnit;
}

public int getId(){
    return id;
}

public String getProductName(){
    return productName;
}

public int getPricePerUnit(){
    return pricePerUnit;
}

}

 class ShoppingCart{

    public int cartId;
    public int userId;
    public ArrayList<Product> productList = new ArrayList<>();
    
    public void setCartId(int cartId){
        this.cartId = cartId;
    }

    public void setUserId(Customer c){
        this.userId = c.userId;
    }

    public void setProductList(Product p){
        productList.add(p);
    }
    
    public int getCartId(){
        return cartId;
    }

    public int getUserId(){
        return userId;
    }

    public void getProductList(){
        for(Product p : productList){
            System.out.println(p.id);
            System.out.println(p.productName);
            System.out.println(p.pricePerUnit);
        }
    }
 }

 class Payment{

    public int paymentId;
    public int totalAmount;
    public String status;
    
    public void setPaymentId(int paymentId){
        this.paymentId = paymentId;
    }

    public void setTotalAmount(int totalAmount){
        this.totalAmount = totalAmount;
    }

    public void setStatus(String status){
        this.status = status;
    }

    public int getPaymentId(){
        return paymentId;
    }

    public int getTotalAmount(){
        return totalAmount;
    }

    public String getStatus(){
        return status;
    }

    public void calculatePrice(ShoppingCart s){
        int total = 0;
        for(Product p : s.productList){
            total += p.pricePerUnit;
        }
        
        System.out.println("Total Price is: "+ total);
    }

    public void makePayment(){
        System.out.println("Payment has been made!");
    }

 }

 class Customer{
    
    public int userId;
    public String name;
    public int phoneNo;

    public void setUserId(int userId){
        this.userId = userId;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setPhoneNo(int phoneNo){
        this.phoneNo = phoneNo;
    }

    public int getUserId(){
        return userId;
    }

    public String getName(){
        return name;
    }

    public int getPhoneNo(){
        return phoneNo;
    }

    public void registerUser(ArrayList<Customer> customerList){
        customerList.add(this);
    }


 }

public class Problem_9 {

    
public ArrayList<Customer> customerList = new ArrayList<>();

    
}
