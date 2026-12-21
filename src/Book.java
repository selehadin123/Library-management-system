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

    public Book() {
    }

    public Book(String bookId, String ISBN, String title,
                String author, String publisher, int publishYear) {

        this.bookId = bookId;
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.publishYear = publishYear;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    public int getAvailability() {
        return 0;
    }

    public void updateDetails() {
    }

}
// end Book