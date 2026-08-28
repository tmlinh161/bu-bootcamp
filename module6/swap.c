#include <stdio.h> 
 
void swap(int *a, int *b) { 
    int temp = *a;  
    *a = *b;    
    *b = temp;      
} 
 
void broken_swap(int a, int b) {
    int temp = a;  
    a = b;    
    b = temp;  
}

int main() { 
    int x; 
    int y; 
 
    printf("Enter first number: ");
    scanf("%d", &x);
 
    printf("Enter second number: ");
    scanf("%d", &y);

    broken_swap(x, y);
    
    printf("Broken swap because the function receives copies, not addresses:  x = %d, y = %d\n", x, y);   

    printf("Before swap: x = %d, y = %d\n", x, y); 
 
    swap(&x, &y); 
 
    printf("After swap:  x = %d, y = %d\n", x, y); 
 
    return 0;
} 
