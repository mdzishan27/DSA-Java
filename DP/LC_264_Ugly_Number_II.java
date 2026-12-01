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
