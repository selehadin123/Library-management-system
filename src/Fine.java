

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:49:02 PM
 */
public class Fine {

	private String fineId;
	private Date fineDate;
	private decimal amount;
	private FineStatus status;
	private decimal paidAmount;

	public Fine(){

	}

	public void finalize() throws Throwable {

	}
	public decimal calculateFine(){
		return 0;
	}

	public void markAsPaid(){

	}
}//end Fine