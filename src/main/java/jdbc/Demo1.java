package jdbc;

import java.sql.Connection;
import java.util.List;

import p1.Read;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try
		{
			StudentDAO st=new StudentDAO();
			int ch=0;
			do {
				System.out.println("enter 0 for exit and 1 for display");
				ch=Read.sc.nextInt();
				switch (ch) {
				case 0:
					System.out.println("thanks for using this service");
					st=null;
					break;
				case 1:
					List<StudentDTO>l1=st.getallstudent();
					l1.forEach(System.out::println);
					break;
				case 2:
					StudentDTO ob=new StudentDTO();
					System.out.println("enter roll no");
					ob.setSroll(Read.sc.nextInt());
					System.out.println(st.getbyid(ob));
					break;
					
				case 3:
					StudentDTO ob1=new StudentDTO();
					System.out.println("enter rollno to delete student details");
					ob1.setSroll(Read.sc.nextInt());
					System.out.println(st.deletebyid(ob1));
					break;
					
				case 4:
					StudentDTO ob2=new StudentDTO();
					System.out.println("enter student details");
					ob2.setSroll(Read.sc.nextInt());
					ob2.setFirst_name(Read.sc.next());
					ob2.setLname(Read.sc.next());
					ob2.setDob(Read.sc.next());
					ob2.setGender(Read.sc.next());
					System.out.println(st.insertdetails(ob2));
					break;
					
				default:
					System.out.println("plz enter correct input");
					break;
				}
			}while(ch!=0);
				
		}
		catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
