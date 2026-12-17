

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:48:35 PM
 */
public class BorrowRecord {

	private String borrowId;
	private Date issueDate;
	private Date dueDate;
	private Date returnDate;
	private BorrowStatus status;
	public BookCopy m_BookCopy;
	public Fine m_Fine;

	public BorrowRecord(){

	}

	public void finalize() throws Throwable {

	}
	public Boolean isOverdue(){
		return false;
	}

	public Int daysOverdue(){
		return 0;
	}

	public void closeLoan(){

	}
}//end BorrowRecord