package project2;

import p1.Read;

public class Welcome {
	static public void header()
	{
		String s1="""
				%s
				%s
				%s
				""";
		System.out.println(s1.formatted("-".repeat(32),"WELCOME TO TAX CALCULATION APP","-".repeat(32)));
	}
	
	
}
