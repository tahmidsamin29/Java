package Problem6;

import java.util.ArrayList;

class Books{
public int Bookid;
public String BookName;
public String BookAuthor;
public String YearofPub;
public float Price;
public String Status;

public ArrayList<Books> Books = new ArrayList<>();

Books(int Bookid, String BookName, String BookAuthor, String YearofPub, float Price, String Status){
this.Bookid=Bookid;
this.BookName=BookName;
this.BookAuthor=BookAuthor;
this.YearofPub=YearofPub;
this.Price=Price;
this.Status=Status;
}

public void addNewBooks(){
   Books.add(this);
}

void DeleteBooks(){
for(Books b : Books){
   if(this.Bookid == b.Bookid){
      Books.remove(b);
   }
}
}
void DisplayBookDetails(){
System.out.println("Book Id: " + Bookid);
System.out.println("Book Name: " + BookName);
System.out.println("Book Author: " + BookAuthor);
System.out.println("Year of Publication: " + YearofPub);
System.out.println("Book Price: " + Price);
System.out.println("Book Status: " + Status);
}
void InquiryBook(){
   int bookFound = 0;
   for(Books b : Books){
      if(this.BookName == b.BookName){
         b.DisplayBookDetails();
         bookFound = 1;
      }
   }
   if(bookFound == 0){
      System.out.println("Book isn't available");
   }
}
}

class Librarian{
   public int id;
   public String name;

   public ArrayList<Books> Books = new ArrayList<>();   
   public ArrayList<User> Users = new ArrayList<>();


   public void searchBook(String searchName){
      int bookFound = 0;
      for(Books b : Books){
         if(searchName == b.BookName){
            System.out.println(searchName + "Book Found!");
            bookFound = 1;
         }
      }
      if(bookFound == 0){
         System.out.println(searchName + "Book not found");
      }
   }

   public boolean VerifyMember(){
      System.out.println("User verified");
      return true;
      }

   

   public void orderBooks(){
      System.out.println("Books ordered");
   }

   public void sellBooks(){
      System.out.println("Books sold");
   }
}

class Publisher{
   public int id;
   public String name;
   public String address;
   public int phoneNo;

   public void AddPub(){
      System.out.println("Publications added");
   }

   public void ModifyPub(){
      System.out.println("Publications modified");
   }

   public void DeletePub(){
      System.out.println("Publications deleted");
   }

   public void OrderStatus(){
      System.out.println("Order Status shown");
   }
}

class User{
   public int userId;
   public String userName;
   public String userAddress;
   public int phoneNo;

   public ArrayList<Books> Books = new ArrayList<>();
   public ArrayList<User> Users = new ArrayList<>();

   public void returnBooks(){
      System.out.println("Books returned");
   }

   public int PayFine(int date){
      System.out.println("Payment done");
      return date;
   }

   public void AddNewUser(){
      Users.add(this);
   }

   public void DeleteUser(){
      for(User u : Users){
         if(this.userId == u.userId){
            Users.remove(u);
         }
      }
   }

   public void UpdateDetails(){
      System.out.println("Details updated");
   }

   public void BookPurchase(){
      System.out.println("Book purchased");
   }
}

public class Problem6_1 {


   public static void main(String[] args) {

    
   } 
}
