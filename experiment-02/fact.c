#include <stdio.h>

int main(void) {
    int a;
    if (scanf("%d", &a) != 1) return 1;
    if (a < 0 || a > 20) return 1;
    unsigned long long result = 1;
    for (int i = 2; i <= a; i++) result *= i;
    printf("%llu\n", result);
    return 0;
}
