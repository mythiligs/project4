package project2;

import java.util.List;
import project2.PropertyDTO;
public interface IPropertyDAO {
	public void addproperty(PropertyDTO ob) throws Exception;
	public List<PropertyDTO>getallproperties()throws Exception;
	public PropertyDTO getpropertybyid(int id)throws Exception;
	public void update(int id,double tax)throws Exception;
}
