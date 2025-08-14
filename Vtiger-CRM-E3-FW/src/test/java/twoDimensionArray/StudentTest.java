package twoDimensionArray;

import org.testng.annotations.Test;

public class StudentTest {
	@Test
	public void studentTest() {
		String[][] students = new String[5][2];
		students[0][0]="Amit";
		students[0][1]="Kumar";
		
		students[1][0]="Suraj";
		students[1][1]="Kumar";
		
		students[2][0]="Ajay";
		students[2][1]="Kumar";
		
		students[3][0]="Gaurav";
		students[3][1]="Kumar";
		
		students[4][0]="Nityam";
		students[4][1]="Kumar";
	        
	    // Loop for all rows
	     for(String[] x:students) {
	     			
	     	// Loop for all elements of current row
	     	for(String y:x) {
	     		System.out.println(y);
	     	}
	     	System.out.println("------------");
	     }		
	}
}
