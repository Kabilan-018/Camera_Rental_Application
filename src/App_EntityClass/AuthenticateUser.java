package App_EntityClass;

public class AuthenticateUser {
	
	public static boolean ValidateUser(String username, String password) {
		
		
		if(username.equals("admin") && password.equals("admin123")) {
			return true;
		}
		
		return false;
	}
}
