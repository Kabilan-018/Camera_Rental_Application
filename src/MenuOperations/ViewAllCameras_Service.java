package MenuOperations;


import java.util.Map;
import java.util.TreeMap;

import App_EntityClass.Camera;


public class ViewAllCameras_Service {
	
	public static void View_All_Camera(TreeMap<Integer, Camera> items) {
		
		 System.out.println("--------------------------------------------------------------------------------------");
	     System.out.printf("| %-10s | %-15s | %-15s | %-20s | %-10s|\n",
	             "CAMERA_ID", "CAMERA_BRAND", "CAMERA_MODEL", "CAMERA_PRICE(PER DAY)", "STATUS");
	     System.out.println("--------------------------------------------------------------------------------------");

	     for(Map.Entry<Integer, Camera> map : items.entrySet()) {
	    	 Camera item =  map.getValue();
	         System.out.printf("| %-10d | %-15s | %-15s | %-20.2f | %-10s |\n",
	        		 item.getCamera_id(),
	        		 item.getBrand(),
	        		 item.getModel(),
	        		 item.getPrice(),
	        		 item.getStatus());
	     }

	     System.out.println("--------------------------------------------------------------------------------------");
		
	}


	

	
}
