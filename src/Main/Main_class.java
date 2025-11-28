package Main;

import java.util.Scanner;
import java.util.TreeMap;

import App_EntityClass.AuthenticateUser;
import App_EntityClass.Camera;
import App_EntityClass.Camera_Status;
import MenuOperations.App_Services;

public class Main_class {
	
	
	public static void main(String[] args) {
		TreeMap<Integer, Camera> items = new TreeMap<Integer, Camera>();
		double WalletAmount = 500.00;
		
		items.put(1,new Camera(1,"Something","Some",200.0,Camera_Status.AVAILABLE));
        items.put(2,new Camera(2,"Some","Another",100.0,Camera_Status.RENTED));
        items.put(3,new Camera(3,"NIKON","DSLR-D700",500.0,Camera_Status.AVAILABLE));
		
        
		Scanner sc = new Scanner(System.in);
		
		System.out.println("PLEASE LOGIN TO CONTINUE --");
		System.out.println("+--------------------------------------+");
        System.out.println("|      WELCOME TO CAMERA RENTAL APP    |");
        System.out.println("+--------------------------------------+");
        
        System.out.print("Enter the Username - ");
        String username = sc.next();
        
        System.out.print("Enter the Password - ");
        String password = sc.next();
        
        if(AuthenticateUser.ValidateUser(username, password))
        {
            App_Services.Services(items, WalletAmount);
        }
        else
        {
            System.out.println("OOPS!.You are not a Authenticated User.");
        }
	}
	
}
