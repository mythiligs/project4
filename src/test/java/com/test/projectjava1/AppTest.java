package com.test.projectjava1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.sql.Connection;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import jdbc.Dbconnect;
import jdbc.StudentDAO;
import jdbc.StudentDTO;



public class AppTest {
	
  @Test
  public void testcase1()
  {
	  Assertions.assertTrue(true);
  }
  @Test
  public void dbconnect()
  {
	  try {
		  Connection co=Dbconnect.getConnection();
	  }catch (Exception e) {
		// TODO: handle exception
		  fail();
	}
  }
  
  @Test
  public void dbtest2()
  {
	  try {
		List<StudentDTO>l1=new StudentDAO().getallstudent();
	} catch (Exception e) {
		fail();
	}
  }
  @parameterizedTest
  @ValueSource(ints= {2001,2019,2023})
  public void dbtest(int x)
  {
	  try {
		  StudentDTO ob1=new StudentDTO();
		  ob1.setSroll(x);
		  StudentDTO ob=new StudentDTO().getbyid(ob1);
		  fail();
	  }catch(Exception e) {
		  fail();
	  }
  }
  public void dbtest6() 
  {
	  try
	  {
	  StudentDTO ob1=new StudentDTO();
	  ob1.setSroll(1006);
	  StudentDTO ob=new StudentDAO().getbyid(ob1);
	  assertEquals("myth",ob.getFirst_name());}
	  catch(Exception e)
	  {
		  fail();
	  }
}
}
