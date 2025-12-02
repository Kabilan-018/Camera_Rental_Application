package MenuOperations;

import java.util.Scanner;
import java.util.TreeMap;

import App_EntityClass.Camera;

public class App_Services {
	
	public static void Services(TreeMap<Integer, Camera> items, double WalletAmount) {
		
		while(true){
	        System.out.println("+----------------------------------------+");
	        System.out.println("|              CAMERA APP MENU           |");
	        System.out.println("+----------------------------------------+");
	        System.out.println("| 1. MY CAMERA                           |");
	        System.out.println("| 2. RENT A CAMERA                       |");
	        System.out.println("| 3. VIEW ALL CAMERAS                    |");
	        System.out.println("| 4. MY WALLET                           |");
	        System.out.println("| 5. EXIT                                |");
	        System.out.println("+----------------------------------------+");

	        Scanner sc = new Scanner (System.in);
	        System.out.print("ENTER THE OPTIONS TO PROCEED NEXT:");
	        int option = sc.nextInt();
	        
	        switch(option) {
		        case 1:
		        	MyCamera_Service.MyCamera(items);
		        	break;
		        case 2:
		        	WalletAmount = RentCamera_Service.RentCamera(items, WalletAmount);
		        	break;
		        case 3:
		        	ViewAllCameras_Service.View_All_Camera(items);
		        	break;
		        case 4:
		        	WalletAmount = MyWallet_Service.MyWallet(WalletAmount);
		        	break;
		        case 5:
		        	System.out.println("THE APPLICATION IS CLOSED........................!");
		        	break;	
	        }
	        if(option >= 5) {
	        	break;
	        }
	    }
		System.exit(0);
	}
	
}

