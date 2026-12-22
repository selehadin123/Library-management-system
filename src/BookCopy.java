

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:48:04 PM
 */
public class BookCopy {

	private String copyId;
	private String barcode;
	private copyStatus status;
	private String shelfLocation;
	private Date acquisionDate;

	public BookCopy(){

	}

	public void finalize() throws Throwable {

	}
	public Boolean isAvailable(){
		return false;
	}

	public void updateStatus(){

	}
}//end BookCopy