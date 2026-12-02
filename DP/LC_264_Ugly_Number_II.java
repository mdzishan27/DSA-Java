/*
Problem: 264. Ugly Number II (Medium)

Intuition:
A number is ugly if its prime factors are only 2, 3 and 5. So instead of generating ugly numbers directly, check every positive integer and count how many ugly numbers we find.

Approach:
1. Create an isUgly() helper method to check whether a number is ugly.
2. If n <= 0, return false.
3. Remove all factors of 2, 3 and 5 by repeatedly dividing the number using while loops.
4. If the remaining number becomes 1, it is an ugly number; otherwise, it is not.
5. In nthUglyNumber(), initialise count = 0 and start checking numbers from i = 1.
6. If isUgly(i) returns true, increment count.
7. When count == n, return i because we have found the nth ugly number.
8. Otherwise, increment i and continue checking.

Why and How?
- We use while loops because a number can contain the same prime factor multiple times.
- We use count to track how many ugly numbers have been found.
- We check every positive integer because the nth ugly number is not necessarily equal to n.
- Once count reaches n, the current i is our answer.

Key Idea:
Keep checking consecutive positive integers and count only those whose prime factors are 2, 3 and 5.

Time Complexity: O(U × log U)
- U = value of the nth ugly number.
- We check numbers from 1 to U.
- For each number, we remove its prime factors using repeated division.

Space Complexity: O(1)
- Only a few variables are used.
- No extra data structure is required.
*/

class Solution {

    public boolean isUgly(int n){
       if(n <= 0) return false;
       while(n % 2 == 0) n /= 2;
       while(n % 3 == 0) n /= 3;
       while(n % 5 == 0) n/= 5;

       return n==1;
    }
    public int nthUglyNumber(int n) {
        int count = 0;

        int i = 1;

        while(count < n){
           if(isUgly(i)) count++;
           if(count == n) return i;
           i++;
        }
   
      return i;
        
    }
}


/*
Problem: Ugly Number II (LeetCode 264)
Difficulty: Medium

Intuition:
- An ugly number is a positive number whose prime factors are only 2, 3, and 5.
- We need to find the nth ugly number in increasing order.
- Instead of checking every number, we generate ugly numbers using multiplication by 2, 3, and 5.

Approach: Dynamic Programming (Three Pointers)
1. Create a dp array of size n + 1 to store ugly numbers in increasing order.
2. Initialize dp[1] = 1 because 1 is the first ugly number.
3. Initialize three pointers i2, i3, and i5 to 1 because all three start from the first ugly number.
4. In every iteration, calculate three possible candidates by multiplying the values at these pointers by 2, 3, and 5.
5. Find the minimum among these three candidates because the next ugly number must be the smallest available number.
6. Store this minimum in dp[i] because it is the next ugly number in increasing order.
7. Move the i2 pointer forward if the minimum came from multiplication by 2.
8. Similarly, move i3 and i5 forward if their candidates match the minimum.
9. Use separate if conditions because multiple candidates can produce the same ugly number, and all matching pointers must be updated to avoid duplicates.
10. Repeat until we generate n ugly numbers and return dp[n].

Why Three Pointers?
- Each pointer tracks the position of an already generated ugly number that can be multiplied by 2, 3, or 5.
- They help generate the next possible ugly numbers without checking every integer.
- Updating all matching pointers avoids duplicate ugly numbers.

Key Idea:
- Generate ugly numbers in increasing order using multiplication by 2, 3, and 5.
- Always choose the smallest available candidate.
- Move every pointer that produces the selected number to avoid duplicates.

Time Complexity: O(n)
- We generate each ugly number in one iteration.
- Each iteration performs constant-time operations.

Space Complexity: O(n)
- The dp array stores the first n ugly numbers.
*/

class Solution {

    public int nthUglyNumber(int n) {
        
        int[] dp = new int[n+1];

        int i2;
        int i3; 
        int i5;

        i2 = i3 = i5 = 1;

        dp[1] = 1;

        for(int i=2; i<=n; i++){
            int i2UglyNum = dp[i2]*2;

            int i3UglyNum = dp[i3]*3;

            int i5UglyNum = dp[i5]*5;

            int minUglyNum = Math.min(i2UglyNum,Math.min(i3UglyNum,i5UglyNum));

            dp[i] = minUglyNum;

            if(minUglyNum == i2UglyNum) i2++;

            if(minUglyNum == i3UglyNum) i3++;

            if(minUglyNum == i5UglyNum) i5++;

        }
   
      
        return dp[n];
    }
}
