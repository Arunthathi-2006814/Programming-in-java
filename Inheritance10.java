import java.util.*;

class LibraryItem {
    int id, year;
    String title;

    static int count = 0;

    LibraryItem() {
        id = 0;
        title = "Unknown";
        year = 0;
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem obj) {
        this.id = obj.id;
        this.title = obj.title;
        this.year = obj.year;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book obj) {
        super(obj);
        author = obj.author;
        pages = obj.pages;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook() {
        super();
        edition = 1;
        isRestricted = true;
    }

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {

        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    double lateFee(int days) {
        return 0;
    }
}

class Magazine extends LibraryItem {
    int issueNo;
    String publisher;

    Magazine() {
        super();
        issueNo = 0;
        publisher = "Unknown";
    }

    Magazine(int id, String title, int year,
             int issueNo, String publisher) {

        super(id, title, year);
        this.issueNo = issueNo;
        this.publisher = publisher;
    }

    Magazine(Magazine obj) {
        super(obj);
        issueNo = obj.issueNo;
        publisher = obj.publisher;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNo);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double lateFee(int days) {
        return days * 1;
    }
}

public class Inheritance10 {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        Book b1 = new Book(101, "Java Programming",
                           2024, "James", 500);

        Book b2 = new Book(b1);

        ReferenceBook r1 = new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark", 600, 2, true
        );

        Magazine m1 = new Magazine(
            103, "Science Today", 2025,
            10, "ABC Publications"
        );

        Magazine m2 = new Magazine();

        items.add(b1);
        items.add(b2);
        items.add(r1);
        items.add(m1);
        items.add(m2);

        for (LibraryItem item : items) {

            System.out.println("\n-------------------");

            item.display();

            System.out.println("Late Fee for 5 days: Rs."
                               + item.lateFee(5));
        }

        System.out.println("\nTotal Library Items Created: "
                           + LibraryItem.count);
    }
}