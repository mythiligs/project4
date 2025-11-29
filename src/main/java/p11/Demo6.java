package p11;

import java.io.File;
import java.io.RandomAccessFile;

import p1.Read;

public class Demo6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try
		{
			String fname;
			fname=Read.sc.nextLine();
			File f1=new File(fname);
			RandomAccessFile rm=new RandomAccessFile(f1, "rw");
			long fp=0L;
			int ch;
			while((ch=rm.read())!=-1)
			{
				if(ch==98)
				{
					rm.seek(fp);
					rm.write(65);
				}
				fp++;
			}
			rm.close();
			System.out.println("file processing");
		}
		catch (Exception e) {
			// TODO: handle exception
		}{
			
		}
	}

}
//find and replace equal length and non equal length