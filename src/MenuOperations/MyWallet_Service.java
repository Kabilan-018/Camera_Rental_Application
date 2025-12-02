package MenuOperations;

import java.util.Scanner;

public class MyWallet_Service {
	
	public static double MyWallet(double walletAmount) {
		Scanner sc = new Scanner(System.in);
		
		 System.out.println("-------------------------------------------------");
	     System.out.println("               WALLET DETAILS");
	     System.out.println("-------------------------------------------------");
	     System.out.println("YOUR CURRENT WALLET BALANCE IS - INR. " + walletAmount);
	     System.out.println("-------------------------------------------------");
	     System.out.print("DO YOU WANT TO DEPOSIT MORE AMOUNT TO YOUR WALLET? \n1. YES\n2. NO\nEnter your choice: ");

	     int choice = sc.nextInt();
	     
	     if(choice == 1) {
	    	 System.out.print("ENTER THE AMOUNT TO DEPOSIT: INR. ");
	         double depositAmount = sc.nextDouble();
	         
	         if(depositAmount < 0) {
	        	 System.out.println("-------------------------------------------------");
		         System.out.println("THE ENTERED AMOUNT IS INVALID....! TRY AGAIN.!");
		         System.out.println("-------------------------------------------------");
	         }
	         else {
	        	 walletAmount += depositAmount;
		         System.out.println("-------------------------------------------------");
		         System.out.println("WALLET UPDATED SUCCESSFULLY!");
		         System.out.println("YOUR CURRENT WALLET BALANCE: INR. " + walletAmount);
		         System.out.println("-------------------------------------------------");
	         }
	        
	     }
	     else {
	    	 System.out.println("-------------------------------------------------");
	         System.out.println("NO AMOUNT IS ADDED IN THE WALLET!");
	         System.out.println("-------------------------------------------------");
	     }
	     return walletAmount;
	}

}
