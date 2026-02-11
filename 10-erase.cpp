#include<iostream>
#include<string>

using namespace std;

int main() {

	string st1 = "Ahmedabad";

	st1.insert(2, string("xyz"));
	cout << st1 << endl;
	st1.erase(2,3);
	
	cout << st1 << endl;
 	
	return 0;
}
