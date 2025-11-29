package project2;

public class PropertyDTO {
	private int id;
	private int age_factor;
	private String city;
	private int built_up_area;
	private double base_price;
	private double property_tax;
	
	public PropertyDTO()
	{
		
	}
	public PropertyDTO(int age_factor, String city, int built_up_area, double base_price) {
		super();
		
		this.age_factor = age_factor;
		this.city = city;
		this.built_up_area = built_up_area;
		this.base_price = base_price;
		
	}
	public PropertyDTO(int id, int age_factor, String city, int built_up_area, double base_price, double property_tax) {
		super();
		this.id = id;
		this.age_factor = age_factor;
		this.city = city;
		this.built_up_area = built_up_area;
		this.base_price = base_price;
		this.property_tax = property_tax;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge_factor() {
		return age_factor;
	}

	public void setAge_factor(int age_factor) {
		this.age_factor = age_factor;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getBuilt_up_area() {
		return built_up_area;
	}

	public void setBuilt_up_area(int built_up_area) {
		this.built_up_area = built_up_area;
	}

	public double getBase_price() {
		return base_price;
	}

	public void setBase_price(double base_price) {
		this.base_price = base_price;
	}

	public double getProperty_tax() {
		return property_tax;
	}

	public void setProperty_tax(double property_tax) {
		this.property_tax = property_tax;
	}

	@Override
	public String toString() {
		return "PropertyDTO [id=" + id + ", age_factor=" + age_factor + ", city=" + city + ", built_up_area="
				+ built_up_area + ", base_price=" + base_price + ", property_tax=" + property_tax + "]";
	}
	
	
}
