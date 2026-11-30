import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;


public class Project02AnimalRescue {

	
	public static void main(String[] args) {
		
		// Display program overview
		
		System.out.println("Animal Rescue Center Analysis");
		System.out.println(" ");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
		
		// Run analysis for rescue 1
		System.out.println("\\nReading file: rescue1.txt");
		RescueCenter rescue1 = new RescueCenter("CS1050RescueCenter", 5);
		readAndAnalyze("rescue1.txt", rescue1, "CS1050RescueCenterReport.txt");
		
		// Run analysis for rescue 2
		System.out.println("\\nReading file: rescue2.txt");
		RescueCenter rescue2 = new RescueCenter("Second Chance Rescue", 3);
		readAndAnalyze("rescue2.txt", rescue2, "SecondChanceRescue.txt");
		
		System.out.println("End of program");
	}
        // Helper method to read file and populate rescue center
	public static void readAndAnalyze(String fileName, RescueCenter rescue, String outputFile) { 
		try { 
			File f = new File(fileName);
			Scanner fileScan = new Scanner(f);
			
			while (fileScan.hasNext()) {
				String name = fileScan.next();
				String species = fileScan.next();
				double weight = fileScan.nextDouble();
				double dailyFood = fileScan.nextDouble();
			}
		}
	}
}
