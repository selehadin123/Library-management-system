

/**
 * @author pc
 * @version 1.0
 * @created 21-Dec-2026 12:11:44 AM
 */
public class Book {

	private String bookId;
	private String ISBN;
	private String title;
	private String author;
	private String publisher;
	private Int publishYear;
	public BookCopy m_BookCopy;
	public BorrowRecord m_BorrowRecord;

	public Book(){

	}

	public void finalize() throws Throwable {

	}
	public Int getAvailability(){
		return 0;
	}

	public void updateDetails(){

	}
}//end Book