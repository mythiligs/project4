package project2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VehicleDAO implements IVehicleDAO{

	@Override
	public void addvehicle(VehicleDTO ob) throws Exception {
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("insert into vehicledetails(Rgno,brand,velocity,cartype,seats,cost)values(?,?,?,?,?,?)");
		ps.setInt(1, ob.getRgno());
		ps.setString(2, ob.getBrand());
		ps.setInt(3, ob.getVelocity());
		ps.setString(4, ob.getCartype());
		ps.setInt(5,ob.getSeats());
		//ps.setString(5, ob.getCartype());
		ps.setDouble(6, ob.getCost());
	//	ps.setDouble(7, ob.getTax());
		ps.executeUpdate();
		
	}

	@Override
	public List<VehicleDTO> getallproperties() throws Exception {
		// TODO Auto-generated method stub
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("select * from vehicledetails");
		ResultSet rs=ps.executeQuery();
		List<VehicleDTO>li=new ArrayList<>();
		while(rs.next())
		{
			li.add(new VehicleDTO(rs.getInt("Rgno"),rs.getString("brand"),rs.getInt("velocity"),rs.getInt("seats"),rs.getString("cartype"),rs.getDouble("cost"),rs.getDouble("tax")));
			
		}
		return li;
		
	}

	@Override
	public VehicleDTO getpropertybyid(int id) throws Exception {
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("select * from vehicledetails where Rgno=?");
		ps.setInt(1, id);
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			return new VehicleDTO(rs.getInt("Rgno"),rs.getString("brand"),rs.getInt("velocity"),rs.getInt("seats"),rs.getString("cartype"),rs.getDouble("cost"),rs.getDouble("tax"));
		}
		return null;
		
	}

	@Override
	public void update(int id, double tax) throws Exception {
		Connection conn=Dbconnect.getConnection();
		PreparedStatement ps=conn.prepareStatement("update vehicledetails set tax=? where Rgno=? ");
		ps.setDouble(1, tax);
		ps.setInt(2, id);
		ps.executeUpdate();
		
	}

}
