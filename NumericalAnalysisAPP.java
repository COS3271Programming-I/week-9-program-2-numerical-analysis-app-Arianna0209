package week9;

import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class NumericalAnalysisAPP {
	
	// This program reads numbers from a file and tells the user how many numbers there are, what their average is,
	// what the smallest and largest numbers are, and what their range is.
	
	static Scanner datainput = new Scanner(System.in);
	public static void main(String[] args) throws FileNotFoundException {
		// Tell the user what the program does:
		System.out.println("This program reads numbers from a file and tells you how many numbers there are, what their average is,"
				+ "\nwhat the smallest and largest numbers are, and what their range is.\n");
		
		// Set up scanner for the file:
		String fileName = "C:\\Users\\arian_a5ouxb2\\eclipse-workspace\\myproject\\src\\week9\\NumericalAnalysisFile";
		File numberFile = new File(fileName);
		Scanner numberInput = new Scanner(numberFile);
		
		// Declare variables:
		double next;
		double numberCount = 0;
		List<Double> numberList = new ArrayList<>();
		
		
		// Identify and count the numbers in the file:
		while (numberInput.hasNextDouble()) {
			next = numberInput.nextDouble();
			System.out.println(next);
			numberCount++;
			numberList.add(next);
		}
		
		// Close the scanner:
		numberInput.close();
		
		// Print the list of numbers:
		System.out.println("\nThe numbers in list format: " + numberList);
		
		// Declare the file statistics variables:
		double average, highestValue, lowestValue, range;
		double total = 0;
		
		// Calculate the average:
		for (int count = 0; count < numberList.size(); count++) {
			total = total + numberList.get(count);
		}
		average = total/numberList.size();
		
		// Calculate the range:
		numberList.sort(null);
		lowestValue = numberList.get(0);
		highestValue = numberList.get(numberList.size()-1);
		range = highestValue - lowestValue;
		
		// Print the results:
		System.out.format("\nThere are %.0f numbers in the text file, and their average is %.1f.",
				numberCount, average);
		System.out.format("\nThe highest number is " + highestValue + ", and the lowest number is " + lowestValue
				+ ", which makes a range of " + range + ".");
		
		// Tell the user the program is finished:
		System.out.println("\n\nProgram ended.");
		
	
	}

}
