#include <stdio.h> 

void print_math (int *a, int *b) {
    int sum = *a + *b;
    int product = *a * *b;
    printf("Sum: %d\n", sum);
    printf("Product: %d\n", product);
}

int main() { 
    int x;
    int y;
  
    printf("Enter first number: ");
    scanf("%d", &x);
 
    printf("Enter second number: ");
    scanf("%d", &y);
 
    print_math(&x, &y);

    return 0;
}