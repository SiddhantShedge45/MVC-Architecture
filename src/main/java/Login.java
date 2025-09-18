
public class Login {

	private String uname;
	private String pass;

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}
	
	public boolean validate() {
		if (uname.equals("sdac")&&pass.equals("sdac")) {
			return true;
		} else {
			return false;
		}
	}

}