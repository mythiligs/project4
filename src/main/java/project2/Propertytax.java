package project2;

import java.util.List;

import jdbc.StudentDTO;
import p1.Read;

public class Propertytax {
	
	static IPropertyDAO ob2=new PropertDAO();
	
	public static void propertytax() throws Exception
	{
		int ch=0;
		
		do {
			System.out.println("1.ADD PROPERTY DETAILS");
			System.out.println("2.CALCULATE PROPERTY TAX");
			System.out.println("3.DIAPLAY ALL PROPERTIES");
			System.out.println("4.BACK TO MAIN MENU");
			ch=Read.sc.nextInt();
			switch (ch) {
			case 1:
				addproperty();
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
private static void addproperty() throws Exception {
		
		System.out.println("ENTER THE PROPERTY DETAILS - ");
		System.out.print("ENTER THE BASE VALUE OF LAND - ");
		double base_price=Read.sc.nextDouble(); 
		System.out.print("ENTER THE BUILT-UP AREA OF LAND - ");
		int built_up_area=Read.sc.nextInt();
		System.out.print("ENTER THE AGE OF LAND IN YEARS - ");
		int age=Read.sc.nextInt();
		System.out.print("IS THE LAND LOCATED IN CITY?(Y: YES, N: NO) - ");
		String city=Read.sc.next();
		
		ob2.addproperty(new PropertyDTO( age, city,built_up_area,base_price));
		
	}
	private static  void showall() throws Exception {
		List<PropertyDTO>li=ob2.getallproperties();
		System.out.println(" ID AREA BASE PRICE AGE CITY TAX");
		for(PropertyDTO p:li)
		{
			
			p.getId();
			p.getBuilt_up_area();
			p.getBase_price();
			p.getAge_factor();
			p.getCity();
			p.getProperty_tax();
		}
		
	}
	private static void calculatetax() throws Exception {
		System.out.print("ENTER PROPERTY ID TO CALCULATE TAX: ");
		int id=Read.sc.nextInt();
		double tax = 0;
		PropertyDTO p=ob2.getpropertybyid(id);
		if(p==null)
		{
			System.out.println("invalid");
		}
		if(p.getCity().equalsIgnoreCase("y"))
		{
			 tax=(p.getBuilt_up_area()*p.getAge_factor()*p.getBase_price())+(0.5*p.getBuilt_up_area());
		}
		if(p.getCity().equalsIgnoreCase("n"))
		{
			 tax=(p.getBuilt_up_area()*p.getAge_factor()*p.getBase_price());
		}
		
		ob2.update(id, tax);
		System.out.println("updates tax"+tax);
		
	}
	
}
