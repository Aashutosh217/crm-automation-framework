package twoDimensionArray;

public class AnimalTest {
	public String[][] animalTest() {
		String[][] animals = new String[5][2];
		animals[0][0] = "Animal";
		animals[0][1] = "Lion";
		
        animals[1][0] = "Bird";    
        animals[1][1] = "Parrot";
        
        animals[2][0] = "Fish";    
        animals[2][1] = "Shark";
        
        animals[3][0] = "Reptile"; 
        animals[3][1] = "Snake";
        
        animals[4][0] = "Mammal";  
        animals[4][1] = "Cow";

		
		/* // Loop for all rows
        for (int i = 0; i < animals.length; i++) {

            // Loop for all elements of current row
            for (int j = 0; j < animals[i].length; j++) {
                System.out.println(animals[i][j] + " ");
            }
            System.out.println("-----------");
		}*/
     return animals;
	}
}
