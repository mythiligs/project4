package project2;

import java.util.List;

import p1.Read;

public class Vehicletax {
	static IVehicleDAO ob2=new VehicleDAO();
	static String ch1="";
	public static void vehicletax() throws Exception
	{
		int ch=0;
		
		do {
			System.out.println("1.ADD VEHICLE DETAILS");
			System.out.println("2.CALCULATE VEHICLE TAX");
			System.out.println("3.DIAPLAY ALL VEHICLE");
			System.out.println("4.BACK TO MAIN MENU");
			ch=Read.sc.nextInt();
			switch (ch) {
			case 1:
				addvehicle();
				break;
			case 2:
				calculatetax();
				break;
			case 3:
				showall();
				break;
			case 4:
				return;
			default:
				System.out.println("not in option");
				break;
			}
		} while (ch!=0);
	}
private static void addvehicle() throws Exception {
		
		System.out.println("ENTER THE VEHICLE DETAILS - ");
		System.out.print("ENTER THE VEHICLE REGISTRATION NUMBER - ");
		int rgno=Read.sc.nextInt(); 
		System.out.print("ENTER BRAND OF THE VEHICLE - ");
		String brand=Read.sc.next();
		System.out.print("ENTER THE MAXIMUM VELOCITY OF THE VEHICLE(KMPH) - ");
		int velocity=Read.sc.nextInt();
		System.out.print("ENTER CAPACITY(NUMBER OF SEATS) OF THE VEHICLE - ");
		int seat=Read.sc.nextInt();
		System.out.println("CHOOSE THE TYPE OF THE VEHICLE");
		System.out.println("1.PETROL DRIVEN");
		System.out.println("2.DIESEL DRIVEN");
		System.out.println("3.CNG/LPG DRIVEN");
		int ch=Read.sc.nextInt();
		System.out.print("ENTER THE PURCHASE COST OF THE VEHICLE");
		int cost=Read.sc.nextInt();
		if(ch==1) 
			{
			ch1="petrol";
			}
		if(ch==2) 
		{
		 ch1="diesel";
		}
		if(ch==3) 
		{
		 ch1="cng";
		}
		ob2.addvehicle(new VehicleDTO(rgno,brand,velocity,seat,ch1,cost));
		
	}
	private static  void showall() throws Exception {
		List<VehicleDTO>li=ob2.getallproperties();
		System.out.println("");
		for(VehicleDTO p:li)
		{
			System.out.println(p.getRgno()+" "+p.getBrand()+" "+p.getCartype()+" "+p.getCost()+" "+p.getTax());
		}
		
	}
	private static void calculatetax() throws Exception {
		System.out.print("ENTER THE REGISTRATION NUMBER TO CALCULATE VEHICLE TAX: ");
		int rgno=Read.sc.nextInt();
		double tax = 0;
		VehicleDTO p=ob2.getpropertybyid(rgno);
		if(p==null)
		{
			System.out.println("invalid");
		}
		if(p.getCartype().equals("petrol"))
		{
			tax=p.getVelocity()+p.getSeats()+(0.1*p.getCost());
		}
		if(p.getCartype().equals("diesel"))
		{
			 tax=p.getVelocity()+p.getSeats()+(0.11*p.getCost());
		}
		if(p.getCartype().equals("diesel"))
		{
			 tax=p.getVelocity()+p.getSeats()+(0.12*p.getCost());
		}
		
		
		ob2.update(rgno, tax);
		System.out.println("updates tax"+tax);
		
	}
}
