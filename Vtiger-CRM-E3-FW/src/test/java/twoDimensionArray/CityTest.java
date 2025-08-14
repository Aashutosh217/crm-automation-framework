package twoDimensionArray;

import org.testng.annotations.Test;

public class CityTest {
	@Test
	public void cityTest() {
		String[][] cities = new String[5][2];
		cities[0][0]="Gujarat";
		cities[0][1]="Ahmedabad";
		
		cities[1][0]="Bihar";
		cities[1][1]="Patna";
		
		cities[2][0]="Uttar Pardesh";
		cities[2][1]="Lucknow";
		
		cities[3][0]="New Delhi";
		cities[3][1]="New Ashok Nagar";
		
		cities[4][0]="Madhya Pardesh";
		cities[4][1]="Ujjain";
		
		 // Loop for all rows
        for (int i = 0; i < cities.length; i++) {

            // Loop for all elements of current row
            for (int j = 0; j < cities[i].length; j++) {
                System.out.println(cities[i][j] + " ");
            }
            System.out.println("-----------");
        }
	}
}
