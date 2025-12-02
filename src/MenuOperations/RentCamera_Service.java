package MenuOperations;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import App_EntityClass.Camera;
import App_EntityClass.Camera_Status;

public class RentCamera_Service {
	
	public static double RentCamera(TreeMap<Integer, Camera> items, double WalletAmount) {
		Scanner sc = new Scanner(System.in);
		
		 System.out.println("FOLLOWING IS THE LIST OF AVAIABLE CAMERA(S) -");
		 System.out.println("=======================================================================================");
	     System.out.printf("| %-10s | %-15s | %-15s | %-20s | %-10s|\n",
	             "CAMERA_ID", "CAMERA_BRAND", "CAMERA_MODEL", "CAMERA_PRICE(PER DAY)", "STATUS");
	     System.out.println("=======================================================================================");
	     
	     for(Map.Entry<Integer, Camera> map : items.entrySet()) {
	    	 Camera item =  map.getValue();
	    	 if(item.getStatus().equals(Camera_Status.AVAILABLE)) {
	    		 System.out.printf("| %-10d | %-15s | %-15s | %-20.2f | %-10s |\n",
		        		 item.getCamera_id(),
		        		 item.getBrand(),
		        		 item.getModel(),
		        		 item.getPrice(),
		        		 item.getStatus());
	    	 }
	     }
	     
	     System.out.println("=======================================================================================");
	     System.out.print("ENTER THE CAMERA ID YOU WANT TO RENT - ");
	     int RentId = sc.nextInt();
	     
	     Camera RentCamera = items.get(RentId);
	     
	     double WalletAmount1 = WalletAmount;
	     
	     if(items.containsKey(RentId) &&  WalletAmount >= RentCamera.Price && RentCamera.Status.equals(Camera_Status.AVAILABLE)) {
	    	 WalletAmount1 = WalletAmount - RentCamera.Price;
	    	 RentCamera.Status = Camera_Status.RENTED;
	    	 System.out.println("THE CAMERA YOU SELECTED TO RENT IS - " + RentCamera.Brand + " " + 
 		 			"MODEL - " + RentCamera.Model + " WITH RENT RUPEES " + RentCamera.Price + " INR");
	    	 
	    	 System.out.println("YOUR TRANSACTION WAS SUCCESSFULLY COMPLETED");
	     }
	     
	     else if(!items.containsKey(RentId)){
	    	 System.out.println("THE CAMERA ID IS NOT AVAILABLE IN THE LIST--- INVALID");
	     }
	     
	     else {
	    	 System.out.println("THE CAMERA IS NOT AVAILABLE FOR RENT YOU CAN'T BY IT...........!");
	     }
	     
	     return WalletAmount1;
	}
}
