package p4;

public class Demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AddDTO dto=new AddDTO();
		dto.setN1(5);
		dto.setN2(6);
		
		Arihmetic2Interface obj=new Add();
		obj.setData(dto);
		obj.cal();
		obj.display();
	}

}
