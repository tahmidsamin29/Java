package Problem6;

class Books{
public int Bookid;
public String BookName;
public String BookAuthor;
public String YearofPub;
public float Price;
public String Status;

void AddNewBooks(int Bookid, String BookName, String BookAuthor, String YearofPub, float Price, String Status){
this.Bookid=Bookid;
this.BookName=BookName;
this.BookAuthor=BookAuthor;
this.YearofPub=YearofPub;
this.Price=Price;
this.Status=Status;
}
void DeleteBooks(){

}
void DisplayBookDetails(){
System.out.println("Book Id: " + Bookid);
System.out.println("Book Name: " + BookName);
System.out.println("Book Author: " + BookAuthor);
System.out.println("Year of Publication: " + YearofPub);
System.out.println("Book Price: " + Price);
System.out.println("Book Status: " + Status);
}
void InquiryBook(int searchId){
   if(this.Bookid==searchId){
      if(this.Status=="Available"){
         System.out.println(this.Bookid + " book found!");
         DisplayBookDetails();
      }
      else{
         System.out.println("Book is unavailable.");
      }
   }
   else{
      System.out.println("Id mismatch!");
   }
}
}

public class Problem6_1 {
   public static void main(String[] args) {
      Books b1 = new Books()
    
   } 
}
