 package MenuOperations;

import java.util.Scanner;
import java.util.TreeMap;

import App_EntityClass.Camera;
import App_EntityClass.Camera_Status;

public class MyCamera_Service {
	
	public static void MyCamera(TreeMap<Integer, Camera> items) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("-------------------------------------------------");
        System.out.println("----> THIS IS MY CAMERA SERVICES:");
        System.out.println("-------------------------------------------------");

        while (true) {
            
            System.out.println("1. ADD ");
            System.out.println("2. REMOVE ");
            System.out.println("3. VIEW MY CAMERAS");
            System.out.println("4. GO TO THE PREVIOUS MENU");
            
            System.out.print("ENTER THE OPTIONS IN MY CAMERA SERVICES: ");
            int option = sc.nextInt();
            System.out.println("-------------------------------------------------");
            
            
            switch(option) {
	            case 1:
	            	System.out.print("ENTER THE CAMERA ID: ");
	                int id = sc.nextInt();
	                
	                if(items.containsKey(id)) {
	                	System.out.println("--------------------------------------------------------------------------------------");
		                System.out.println(" THE CAMERA ID HAS BEEN ALREADY AVIALABLE IN THE LIST , PLEASE PROVIDE DIFFERENT ID");
		                System.out.println("--------------------------------------------------------------------------------------");
	                }
	                
	                else {
	                	System.out.print("ENTER THE CAMERA BRAND: ");
		                String brand = sc.next();
		                System.out.print("ENTER THE CAMERA MODEL: ");
		                String model = sc.next();
		                System.out.print("ENTER THE CAMERA PRICE(PER DAY): ");
		                double price = sc.nextDouble();
		                Camera_Status status = Camera_Status.AVAILABLE;

		                items.put(id, new Camera(id, brand, model, price, status));
		                System.out.println("-------------------------------------------------");
		                System.out.println("  YOUR CAMERA HAS BEEN SUCCESSFULLY ADDED TO THE MENU");
		                System.out.println("-------------------------------------------------");
	                }
	          
	                break;
	                
	            case 2:
	            	 System.out.print("ENTER THE CAMERA ID TO REMOVE: ");
	                 int id1 = sc.nextInt();

	                 if (items.containsKey(id1)) {
	                     items.remove(id1);
	                     System.out.println("-------------------------------------------------");
	                     System.out.println("  CAMERA SUCCESSFULLY REMOVED FROM THE MENU");
	                     System.out.println("-------------------------------------------------");
	                 } else {
	                     System.out.println("-------------------------------------------------");
	                     System.out.println("  THE CAMERA ID IS NOT IN THE MENU!");
	                     System.out.println("-------------------------------------------------");
	                 }
	                 break;
	                 
	            case 3:
	            	ViewAllCameras_Service.View_All_Camera(items);
	            	break;
	            	
	            case 4:
	            	System.out.println("-------------------------------------------------");
	                System.out.println("----------------> GOING TO THE MENU PAGE. <----------------");
	                System.out.println("-------------------------------------------------");
	                break;
            }
            
            if(option >= 4) {
            	break;
            }
        }
	}
}
