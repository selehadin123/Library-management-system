

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:45:50 PM
 */
public class Librarian extends Person {

	private String employeeId;
	private LibrarianRole role;
	public BorrowRecord m_BorrowRecord;

	public Librarian(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}
	public BorrowRecord issueBook(){
		return null;
	}

	public void receiveBook(){

	}

	public void manageBooks(){

	}
}//end Librarian