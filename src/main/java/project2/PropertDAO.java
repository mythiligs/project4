package project2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PropertDAO implements IPropertyDAO {
	
	@Override
	public void addproperty(PropertyDTO ob) throws Exception  {
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("insert into addpropertydetails(age_factor,city,built_up_area,base_price,property_tax)values(?,?,?,?,0)");
		ps.setInt(1, ob.getAge_factor());
		ps.setString(2, ob.getCity());
		ps.setInt(3, ob.getBuilt_up_area());
		ps.setDouble(4, ob.getBase_price());
		ps.executeUpdate();
	}

	@Override
	public List<PropertyDTO> getallproperties() throws Exception{
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("select * from addpropertydetails");
		ResultSet rs=ps.executeQuery();
		List<PropertyDTO>li=new ArrayList<>();
		while(rs.next())
		{
			li.add(new PropertyDTO(rs.getInt("id"),rs.getInt("age_factor"),rs.getString("city"),rs.getInt("built_up_area"),rs.getDouble("base_price"),rs.getDouble("property_tax")));
			
		}
		return li;
	}

	@Override
	public PropertyDTO getpropertybyid(int id) throws Exception{
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("select * from addpropertydetails where id=?");
		ps.setInt(1, id);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			return new PropertyDTO(rs.getInt("id"),rs.getInt("age_factor"),rs.getString("city"),rs.getInt("built_up_area"),rs.getDouble("base_price"),rs.getDouble("property_tax"));
		}
		return null;
	}

	@Override
	public void update(int id, double tax)throws Exception {
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("update addpropertydetails set property_tax=? where id=? ");
		ps.setDouble(1, tax);
		ps.setInt(2, id);
		ps.executeUpdate();
	}

}
