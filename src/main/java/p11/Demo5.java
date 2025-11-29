package p11;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Demo5 {
 public static void main(String[] args) {
	try {
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		String a1=br.readLine();
		String a2=br.readLine();
		System.out.println(Integer.parseInt(a2)+Integer.parseInt(a1));
	}catch (Exception e) {
		// TODO: handle exception
		System.out.println(e.getMessage());
	}
}
}
