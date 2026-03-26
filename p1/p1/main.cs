// Name: Ashton Harrell
// Date: 3/13/26 

using System;
using System.Collections.Generic;

class P1 {
	// entry point
	public static void Main(string[] args) {
		// grab user input
		Console.Write("Enter single digit numbers separated by commas: ");
		string? numbers = Console.ReadLine();
		// process user input
		string num_str = "";
		List<int> list = new List<int>();
		foreach (char ch in numbers!) {
			if (ch != ',') {
				list.Add((int)Char.GetNumericValue(ch));
			}
		}
		// format user input
		for (int i = 0; i < list.Count; i++) {
			num_str += list[i];
			if (i + 1 != list.Count) {
				num_str += ", ";
			}
		}
		// print information about user input
		Console.WriteLine($"Your numbers are: [{num_str}]");
		Console.WriteLine($"Minimum number is: {Min(list)}");
		Console.WriteLine($"Average is: {Avg(list)}");
	}

	// returns the minimum number in a list
	static int Min(List<int> list) {
		int min = list[0];
		foreach (int val in list) {
			if (val < min) {
				min = val;
			}
		}
		return min;
	}
	
	// returns the average of the numbers in a list
	static float Avg(List<int> list) {
		float sum = 0;
		float count = 0;
		foreach (int val in list) {
			sum += val;
			count++;
		}
		return sum / count;
	}
}
