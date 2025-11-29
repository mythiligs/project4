package p10;

public class City {
	private String cname;
	private int no;
	public City()
	{
		super();
	}
	public City(String cname, int no) {
		super();
		this.cname = cname;
		this.no = no;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public int getNo() {
		return no;
	}
	public void setNo(int no) {
		this.no = no;
	}
	@Override
	public String toString() {
		return "City [cname=" + cname + ", no=" + no + "]";
	}
	
}
