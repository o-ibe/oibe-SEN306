#include <iostream>

void f(int a, int &b) { 
    a = 2; 
    b = 3; 
}

void print(int a, int b) {
    std::cout << "x = " << a << ", y = " << b << std::endl;
}

int main() {
    int x = 1, y = 1; 
    
    f(x, y);        
    print(x, y);      

    return 0;
}