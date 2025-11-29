package p11;

import p1.Read;

public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String strongpassw = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
		String pwd=Read.sc.nextLine();
		if(strongpassw.matches(pwd))
		{
			System.out.println("strong pwd");
		}
		else
		{
			System.out.println("invalid pwd");
		}

	}

}
