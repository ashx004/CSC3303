// Name: Ashton Harrell
// Date: 3/13/26

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
	// entry point
	public static void main(String[] args) {
		// grab user input
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter single digit numbers separated by commas: ");
		String numbers = scanner.nextLine();
		// process user input
		ArrayList<Integer> list = new ArrayList<>();
		String num_str = "";
		for (char ch : numbers.toCharArray()) {
			if (ch != ',') {
				list.add(Character.getNumericValue(ch));
			}
		}
		// format user input
		for (int i = 0; i < list.size(); i++) {
			num_str += list.get(i);
			if (i + 1 != list.size()) {
				num_str += ", ";
			}
		}
		// print information about user input
		System.out.println("Your numbers are: [" + num_str + "]");
		System.out.println("Minimum number is: " + min(list));
		System.out.println("Average is: " + avg(list));
	}

	// returns the minimum number in a list
	public static int min(ArrayList<Integer> list) {
		int min = list.get(0);
		for (Integer val : list) {
			if (val < min) {
				min = val;
			}
		}
		return min;
	}

	// returns the average of the numbers in a list
	public static float avg(ArrayList<Integer> list) {
		float sum = 0;
		float count = 0;
		for (Integer val : list) {
			sum += val;
			count++;
		}
		return sum / count;
	}
}

