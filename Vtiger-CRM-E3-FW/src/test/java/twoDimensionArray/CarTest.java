package twoDimensionArray;

import org.testng.annotations.Test;

public class CarTest {
	@Test
	public void carTest() {
		String[][] cars = new String[5][2];
		cars[0][0]="Honda";
		cars[0][1]="Civic";
		
		cars[1][0]="Hyundai";
		cars[1][1]="Creta";
		
		cars[2][0]="Maruti";
		cars[2][1]="vitara";
		
		cars[3][0]="BMW";
		cars[3][1]="X1";
		
		cars[4][0]="Mercedes";
		cars[4][1]="c200";
		
		// Loop for all rows
		for(String[] x:cars) {
			
			// Loop for all elements of current row
			for(String y:x) {
				System.out.println(y);
			}
			System.out.println("------------");
		}
	}
}
