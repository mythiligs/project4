package project2;

import p1.Read;

public class Display {

	public static void main(String[] args) throws Exception {
		Welcome.header();
		int ch=0;
		do {
			System.out.println("1.PROPERTY TAX");
			System.out.println("2.VEHICLE TAX");
			System.out.println("3.TOTAL");
			System.out.println("4.EXIT");
			ch=Read.sc.nextInt();
			switch(ch) {
			case 1:
				Propertytax.propertytax() ;
				break;
			case 2:
				Vehicletax.vehicletax();
				break;
			case 3:
			//	total();
				 break;
			case 4:
				//exit();
				break;
			}
				
		} while (ch!=4);
	}

}

