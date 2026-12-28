/*
 * Problem: Minimum Lights
 *
 * Approach: Difference Array + Prefix Sum (Range Updates)
 *
 * Intuition:
 * Each existing bulb can illuminate a range of positions.
 * Instead of updating every position in that range individually,
 * we use a Difference Array to perform range updates efficiently.
 *
 * After marking the coverage of all existing bulbs, we calculate
 * the actual coverage using a prefix sum.
 *
 * If a position is not covered by any bulb, we add a new bulb
 * to cover that position and the next two positions.
 *
 * Approach:
 *
 * 1. Create a Difference Array:
 *    - Create a diff array of size n and initialize it with zero.
 *    - It helps perform range updates without visiting every
 *      position in the covered range.
 *
 * 2. Apply Range Updates for Existing Bulbs:
 *    - Traverse the lights array.
 *    - If lights[i] > 0, an existing bulb is available at index i.
 *    - Calculate its coverage range:
 *
 *          L = max(0, i - lights[i])
 *          R = min(n - 1, i + lights[i])
 *
 *    - Mark the range using:
 *
 *          diff[L] += 1
 *
 *    - If R + 1 is within the array:
 *
 *          diff[R + 1] -= 1
 *
 *    - This marks the beginning and ending of the coverage range.
 *      We avoid updating every index individually.
 *
 * 3. Calculate Actual Coverage Using Prefix Sum:
 *    - Initialize cumSum = 0.
 *    - Traverse the difference array.
 *    - Add diff[i] to cumSum at every position.
 *    - cumSum represents the number of bulbs currently covering
 *      position i.
 *
 * 4. Place a New Bulb if a Position Is Uncovered:
 *    - If cumSum == 0, the current position is not illuminated.
 *    - Increase count because a new bulb is required.
 *    - Update cumSum += 1 to mark the current position as covered.
 *
 *    - The newly placed bulb covers the current position and
 *      the next two positions.
 *    - Calculate its right boundary:
 *
 *          R = min(n - 1, i + 2)
 *
 *    - If R + 1 is within the array, update:
 *
 *          diff[R + 1] -= 1
 *
 *    - This ensures the newly added coverage is removed after
 *      its range ends.
 *
 * 5. Return the Result:
 *    - Return count, which stores the number of additional
 *      bulbs placed.
 *
 * Why Difference Array?
 * - Directly updating every position in a range can take O(n)
 *   time for each bulb.
 * - A difference array performs each range update in O(1).
 * - Prefix sum reconstructs the actual coverage in O(n).
 * - This makes range updates efficient.
 *
 * Key Idea:
 * Use diff[L] += 1 to start coverage and diff[R + 1] -= 1
 * to stop coverage.
 *
 * Prefix sum tells us whether a position is already covered.
 * If coverage is zero, place a new bulb and mark its coverage
 * using another difference-array update.
 *
 * Time Complexity:
 * - Initialize difference array: O(n)
 * - Process existing bulbs and apply range updates: O(n)
 * - Calculate prefix sum and place additional bulbs: O(n)
 * - Overall: O(n)
 *
 * Space Complexity:
 * - O(n) for the difference array.
 */

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        
        //create difference array and intialize wih 0
        int[] diff = new int[n];
        Arrays.fill(diff,0);

        //applying range updates using lights array
        for(int i=0; i<n; i++){
            if(lights[i] > 0){
                int L = Math.max(0,i - lights[i]);
                int R = Math.min(n-1,i + lights[i]);

                diff[L] += 1;

                if(R+1 < n)  diff[R+1] -= 1;
            }
        }

        int cumSum = 0;
        int count = 0;     //bulb

        for(int i=0; i<n; i++){
            cumSum += diff[i];

            if(cumSum == 0){

                count += 1;

                cumSum += 1;

                int R = Math.min(n-1,i+2);

                if(R+1 < n)  diff[R+1] -= 1;
            }
        }

        return count;

    }
}
