#include<iostream>
#include<string>

using namespace std;

int main() {

	string st1 = "Ahmedabad";
	string st2 = " Nadiad";

	string st3 = st1.substr(3, 10);
	cout << st3 << endl;

	cout << st1 << endl << st2 << endl;
	

	return 0;
}
