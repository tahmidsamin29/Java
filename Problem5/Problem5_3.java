package Problem5;

class Book{
    String title;
    String author;

    Book(){
        title = "Unknown";
        author = "Unknown";
    }

    Book(String title){
        this.title = title;
        author = "Unknown";
    }

    Book(String title, String author){
        this.title = title;
        this.author = author; 
    }
}

public class Problem5_3 {
    public static void main(String[] args) {
    Book b1 = new Book("Amar Bangla Boi", "NCTB");
    System.out.println(b1.title);
    System.out.println(b1.author);

    }
}
