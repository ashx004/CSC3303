// Name: Ashton Harrell
// Date: 3/13/26

#include <iostream>
#include <vector>

using namespace std;

float avg(vector<int> list);
int min(vector<int> list);

// entry point
int main() {
	// grab user input
	cout << "Enter single digit numbers separated by commas: ";
	string numbers;
	cin >> numbers;
	// process user input
	string num_str = "";
	vector<int> list = {};
	for (char ch : numbers) {
		if (ch != ',') {
			list.push_back((int) ch - '0');
		}
	}
	// format user input 
	for (int i = 0; i < list.size(); i++) {
		num_str += to_string(list[i]);
		if (i + 1 != list.size()) {
			num_str += ", ";
		}
	}
	// print information about user input
	cout << "Your numbers are: [" << num_str << "]" << endl;
	cout << "Minimum number is: " << min(list) << endl;
	cout << "Average is: " << (float)avg(list) << endl;
}

// returns the minimum number in a list
int min(vector<int> list) {
	int min = list[0];
	for (int val : list) {
		if (val < min) {
			min = val;
		}
	}
	return min;
} 

// returns the average of the numbers in a list
float avg(vector<int> list) {
	float sum = 0;
	float count = 0;
	for (int val : list) {
		sum += val;
		count++;
	}
	return sum / count;
}

