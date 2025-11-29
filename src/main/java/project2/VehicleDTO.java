package project2;

public class VehicleDTO {
	private int Rgno;
	private String brand;
	private int velocity;
	private int seats;
	private String cartype;
	private double cost;
	private double tax;
	public VehicleDTO() {
		super();
	}
	public VehicleDTO(int rgno, String brand, int velocity, int seats, String cartype, double cost, double tax) {
		super();
		this.Rgno = rgno;
		this.brand = brand;
		this.velocity = velocity;
		this.seats = seats;
		this.cartype = cartype;
		this.cost = cost;
		this.tax = tax;
	}
	public VehicleDTO( int rgno,String brand, int velocity, int seats, String cartype, double cost) {
		super();
		this.Rgno = rgno;
		this.brand = brand;
		this.velocity = velocity;
		this.seats = seats;
		this.cartype = cartype;
		this.cost = cost;
	}
	public int getRgno() {
		return Rgno;
	}
	public void setRgno(int rgno) {
		Rgno = rgno;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getVelocity() {
		return velocity;
	}
	public void setVelocity(int velocity) {
		this.velocity = velocity;
	}
	public int getSeats() {
		return seats;
	}
	public void setSeats(int seats) {
		this.seats = seats;
	}
	public String getCartype() {
		return cartype;
	}
	public void setCartype(String cartype) {
		this.cartype = cartype;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public double getTax() {
		return tax;
	}
	public void setTax(double tax) {
		this.tax = tax;
	}
}
