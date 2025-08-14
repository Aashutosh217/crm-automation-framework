package twoDimensionArray;

import org.testng.annotations.DataProvider;

public class EmployeeTest {
	@DataProvider
	public Object[][] employeeTest() {
		Object[][] employees = new Object[5][2];
		employees[0][0]="Mohan";
		employees[0][1]="Kumar";
		
		employees[1][0]="Sohan";
		employees[1][1]="Kumar";
		
		employees[2][0]="Rohan";
		employees[2][1]="Kumar";
		
		employees[3][0]="Amar";
		employees[3][1]="Kumar";
		
		employees[4][0]="Badal";
		employees[4][1]="Kumar";
        
		/*// Loop for all rows
     	for(String[] x:employees) {
     			
     		// Loop for all elements of current row
     		for(String y:x) {
     			System.out.println(y);
     		}
     		System.out.println("------------");
     	}	*/
	return employees;
	}
}
