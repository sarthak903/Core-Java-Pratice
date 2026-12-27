package LibraryManagement;

public class LibraryTest {
    static void main(String[] args) {
        Book book = new Book("Java Programming","James Gosling",101);

        book.displayDetails();

        System.out.println("\nIssuing Book....");
        book.issueBook();
        book.displayDetails();


        System.out.println("\nReturning book........");
        book.returnBook();
        book.displayDetails();
    }
}
