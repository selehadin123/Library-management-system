/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:47:06 PM
 */
public class Book {

  private String bookId;
  private String ISBN;
  private String title;
  private String author;
  private String publisher;
  private int publishYear;
  public BookCopy m_BookCopy;
  public BorrowRecord m_BorrowRecord;

  public Book(){
  }

  public Book(String bookId, String ISBN, String title, String author, String publisher, int publishYear){
    this.bookId = bookId;
    this.ISBN = ISBN;
    
 
