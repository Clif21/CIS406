//Don Wiclif Verne CIS406 OrderEntryPhase1

package orderEntryPhase1;

import java.util.Scanner;

public class OrderEntryPhase1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		
		String itemNumber;
		String itemDescription;
		double itemPrice;
		int quantityOrdered;
		double taxAmount;
		double discountAmount;
		double netAmount;
		
		System.out.println("Order Entry Form");
		System.out.println();
		
		System.out.print("Enter item number: ");
		itemNumber = input.nextLine();
		
		System.out.print("Enter item description: ");
		itemDescription = input.nextLine();
		
		System.out.print("Enter item price: ");
		itemPrice = input.nextDouble();
		
		System.out.print("Enter quantity ordered: ");
		quantityOrdered = input.nextInt();
		
		System.out.print("Enter total tax for the item: ");
		taxAmount = input.nextDouble();
		
		System.out.print("Enter total discount for the item: ");
		discountAmount = input.nextDouble();
		
		System.out.print("Enter net amount for the item: ");
		netAmount = input.nextDouble();
		
		System.out.println();
		System.out.println("Item Number\tDescription\tPrice\tQuantity\tTax\tDiscount\tNet Amount");
		System.out.println(itemNumber + "\t\t" + itemDescription + "\t\t" + itemPrice + "\t"
				+ quantityOrdered + "\t\t" + taxAmount + "\t" + discountAmount + "\t\t" + netAmount);
		

	}

}
