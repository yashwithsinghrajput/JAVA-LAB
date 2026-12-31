class book {

    // Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    // 1. Default Constructor
    book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // 2. Parameterized Constructor (4 parameters)
    book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    // 3. Overloaded Constructor (2 parameters)
    book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    // 4. Overloaded Constructor (3 parameters)
    book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    // Display method
    void display() {
        System.out.println("Book ID   : " + bookId);
        System.out.println("Book Name : " + bookName);
        System.out.println("Author    : " + author);
        System.out.println("Price     : " + price);
        System.out.println("--------------------------");
    }
}

public class BookDriver1 {
    public static void main(String[] args) {

        // 1. Calling Default Constructor
        book b1 = new book();

        // 2. Calling Parameterized Constructor (4 parameters)
        book b2 = new book(102, "Java Programming", "James Gosling", 650.50);

        // 3. Calling Overloaded Constructor (2 parameters)
        book b3 = new book(103, "Python Programming");

        // 4. Calling Overloaded Constructor (3 parameters)
        book b4 = new book(104, "Effective Java", "Joshua Bloch");


        book b5 = new book(108, "java");

        // Display all objects
        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
