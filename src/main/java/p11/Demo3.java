package p11;

import java.util.ArrayList;
import java.util.List;

public class Demo3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Number>num=new ArrayList<>();
		f1(num);
		System.out.println(num);
		
	}
	public static void f1(List<? super Integer>l1) {
		for(int i=1;i<=3;i++)
		{
			l1.add(i);
		}
	
//write a program to validate date and email using regex fn
//create a linked list for employee dto
		
}
}
