// Recursion
class Solution {
    public int fib(int n) {
        if(n<=1) return n;
        return fib(n-1) + fib(n-2);
    }
}


//Recursion + memoization

class Solution {
    public int fibo(int n, int[]dp){
        if(n<=1) return n;
        if(dp[n] != 0) return dp[n];
        int ans = fibo(n-1,dp) + fibo(n-2,dp);
        dp[n] = ans;
        return ans;
    }
    public int fib(int n) {
        int[] dp = new int[n+1];
        return fibo(n,dp);
    }
}



// Tabulation
class Solution {
    public int fib(int n) {
        if(n <=1) return n;
        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }
}

/*
Problem: Fibonacci Number
Approach: Space Optimisation (Bottom-Up DP)

1. Instead of using an array of size n+1 to store all Fibonacci numbers, we only need the previous two values to calculate the current Fibonacci number.

2. Use a dp array of size 3:
   - dp[0] stores the Fibonacci number at i-2.
   - dp[1] stores the Fibonacci number at i-1.
   - dp[2] stores the current Fibonacci number at i.

3. Initialise dp[0] = 0 and dp[1] = 1 as the base cases.

4. Iterate from i = 2 to n:
   - Calculate the current Fibonacci number using dp[2] = dp[0] + dp[1].
   - Update dp[0] = dp[1] to move the previous value forward.
   - Update dp[1] = dp[2] to store the newly calculated value.

5. After the loop, return dp[2], which contains the nth Fibonacci number.

Why Space Optimisation?
We only need the previous two Fibonacci numbers to calculate the next one. There is no need to store the entire DP array.

Time Complexity: O(n)
- We iterate from 2 to n, performing constant-time operations in each iteration.

Space Complexity: O(1)
- We use a fixed-size array of 3 elements, regardless of n.
*/
class Solution {
    public int fib(int n) {
        if(n <=1) return n;
        int[] dp = new int[3];
        dp[0] = 0;
        dp[1] = 1;

        for(int i=2; i<=n; i++){
            dp[2] = dp[0] + dp[1];
            dp[0] = dp[1];
            dp[1] = dp[2];
        }

        return dp[2];
    }
}
