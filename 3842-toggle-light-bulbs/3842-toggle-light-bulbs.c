
int* toggleLightBulbs(int* bulbs, int bulbsSize, int* returnSize) {
    int state[101] = {0};
    
    // Toggle the state of each bulb using bitwise XOR
    for (int i = 0; i < bulbsSize; i++) {
        state[bulbs[i]] ^= 1;
    }
    
    // Allocate memory for the result (at most 100 bulbs can be on)
    int* result = (int*)malloc(101 * sizeof(int));
    int count = 0;
    
    // Collect all bulbs that remain on (already sorted in ascending order)
    for (int i = 1; i <= 100; i++) {
        if (state[i] == 1) {
            result[count++] = i;
        }
    }
    
    *returnSize = count;
    return result;
}

    
   
