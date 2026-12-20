

/**
 * @author hp
 * @version 1.0
 * @created 20-Dec-2026 10:48:48 PM
 */
public class Payment {

	private String paymentId;
	private Date paymentDate;
	private decimal amount;
	private PaymentMethod method;
	private String reference;
	public Fine m_Fine;

	public Payment(){

	}

	public void finalize() throws Throwable {

	}
	public String getReceipt(){
		return "";
	}
}//end Payment
