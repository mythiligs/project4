package Example;

public class StudentBuilder {
	private int id;
	private String name;
	private String city;
	public StudentBuilder()
	{
		
	}
	public StudentBuilder(int id, String name, String city) {
		super();
		this.id = id;
		this.name = name;
		this.city = city;
	}
	@Override
	public String toString() {
		return "StudentBuilder [id=" + id + ", name=" + name + ", city=" + city + "]";
	}
	public static class Builder
	{
		private int id;
		private String name;
		private String city;
		public Builder id(int id)
		{
			this.id=id;
			return this;
		}
		//public Builder 
	}
}
