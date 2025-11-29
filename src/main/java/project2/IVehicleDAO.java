package project2;

import java.util.List;

public interface IVehicleDAO {
	public void addvehicle(VehicleDTO ob) throws Exception;
	public List<VehicleDTO>getallproperties()throws Exception;
	public VehicleDTO getpropertybyid(int id)throws Exception;
	public void update(int id,double tax)throws Exception;
}
