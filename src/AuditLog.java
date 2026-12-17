

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:49:46 PM
 */
public class AuditLog {

	private String logId;
	private String userId;
	private String action;
	private String entity;
	private DateTime actionDate;
	public Administrator m_Administrator;

	public AuditLog(){

	}

	public void finalize() throws Throwable {

	}
	public String getDetails(){
		return "";
	}
}//end AuditLog