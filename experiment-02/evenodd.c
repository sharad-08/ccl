#include <stdio.h>

int main(void) {
    int a;
    if (scanf("%d", &a) != 1) return 1;
    puts(a % 2 == 0 ? "Even" : "Odd");
    return 0;
}
