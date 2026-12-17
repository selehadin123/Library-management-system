

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:42:39 PM
 */
public abstract class Person {

	private String personId;
	private String fullName;
	private String email;
	private String phone;
	private String username;
	private String passwordHash;
	private AccountStatus status;

	public Person(){

	}

	public void finalize() throws Throwable {

	}
	public Boolean login(){
		return false;
	}

	public void changePassword(){

	}

	public String getDetails(){
		return "";
	}
}//end Person