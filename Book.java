package LibraryManagement;

public class Book {
    private String bookname;
    private String author;
    private int bookId;
    private boolean isIssued;

    public Book(String bookname, String author, int bookId) {
      if(bookname== null|| bookname.trim().isEmpty()){
          throw new IllegalArgumentException("Book name cannot be empty");
      }else {


          this.bookname = bookname;
      }
        if(author==null || author.trim().isEmpty()){
            throw new IllegalArgumentException("Author Name Cannot be Empty");
        }else {

            this.author = author;
        }
        if(bookId<=0){
            throw new IllegalArgumentException("Invalid Book ID");
        }else {

            this.bookId = bookId;
        }
        this.isIssued = false;


    }
    public void issueBook(){
        if(isIssued){
            System.out.println("Book is Already Issued");

        } else {
            isIssued =true;
            System.out.println("Book issued successfully ");

        }
    }
    public void returnBook(){
        if(isIssued){
            isIssued = false;
            System.out.println("Book returned Succesfully ");
        }
        else{

            System.out.println("Book is not Issued yet...");
        }
    }
    public String getBookStatus() {
        if (isIssued) {
            return "Issued";
        } else  {
            return "Avaliable";


        }

    }
    public void displayDetails(){
        System.out.println("Book Name :" + bookname);
        System.out.println("Author : " + author);
        System.out.println("Book ID : " +bookId);
        System.out.println("Status : " + getBookStatus());
    }

    }


