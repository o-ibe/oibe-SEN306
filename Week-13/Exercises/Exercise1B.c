#include <stdio.h>

void g(int *p, int q) { 
    *p = 10;
    q = 20;  
}

int main() {
    int m = 5;
    int n = 5;

    g(&m, n);

    printf("m = %d, n = %d\n", m, n); 

    return 0;
}