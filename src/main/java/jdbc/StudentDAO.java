package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	/*private ResultSet performquery(String query)
	{
		
	}*/
	public List<StudentDTO>getallstudent() throws Exception
	{
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("select * from student");
		ResultSet rs=ps.executeQuery();//rs--->point the data stored in memory,points to begining of file(bof)
		List<StudentDTO>l1=new ArrayList<StudentDTO>();
		while(rs.next())
		{
			l1.add(new StudentDTO(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5)));
		}
		return l1;	
	}
	
	public StudentDTO getbyid(StudentDTO ob) throws Exception
	{
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("select * from student where sroll=?");
		ps.setInt(1, ob.getSroll());
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			ob.setFirst_name(rs.getString(2));
			ob.setLname(rs.getString(3));
			ob.setDob(rs.getString(4));
			ob.setGender(rs.getString(5));
			
		}
		else
		{
			throw new Exception("sroll "+ob.getSroll()+" does not exits");
		}
		return ob;
	}
	
	public StudentDTO deletebyid(StudentDTO ob) throws Exception
	{
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("delete from student where sroll=?");
		ps.setInt(1, ob.getSroll());
		ps.executeUpdate();
		return ob;
	}
	public StudentDTO insertdetails(StudentDTO ob) throws Exception
	{
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("insert into student values(?,?,?,?,?)");
		ps.setInt(1, ob.getSroll());
		ps.setString(2, ob.getFirst_name());
		ps.setString(3, ob.getLname());
		ps.setString(4, ob.getDob());
		ps.setString(5, ob.getGender());
		int rs=ps.executeUpdate();
		return ob;
	}
}
