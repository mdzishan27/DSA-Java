/*
Problem: 322. Coin Change
Difficulty: Medium

Intuition:
For every coin, we have two choices:
1. Skip the current coin and move to the next coin.
2. Pick the current coin and reduce the remaining amount.

Since we can use each coin unlimited times, after picking a coin, we stay
at the same index to use it again. Our goal is to find the minimum number
of coins required to make the given amount.

Approach:
1. Start recursion from index 0 with the given amount.

2. Base Case:
   - If all coins are processed and amount == 0, return 0 because no
     more coins are needed.
   - If all coins are processed but amount != 0, return
     Integer.MAX_VALUE to indicate that no valid combination exists.

3. Skip:
   Ignore the current coin and move to the next index without changing
   the remaining amount.

4. Pick:
   - If coins[i] is greater than the remaining amount, we cannot pick it.
   - Otherwise, pick the current coin, add 1 to the coin count, and
     recursively solve for amount - coins[i].
   - Stay at the same index because coins can be used unlimited times.

5. Return the minimum of the pick and skip choices.

Why Integer.MAX_VALUE instead of -1?
Integer.MAX_VALUE represents an impossible or invalid combination.
Since we are finding the minimum number of coins, using a very large
value ensures that an invalid combination will not be selected over
a valid combination.

If we used -1, Math.min() could incorrectly consider an invalid
combination as the minimum answer.

Why long instead of int?
When we calculate:
    1 + coinCount(...)

An impossible recursive path can return Integer.MAX_VALUE.
Using int could cause integer overflow if we add 1 to that value,
resulting in a negative number.

Using long provides a larger range and avoids this overflow in
the recursive calculation.

Key Idea:
- Skip moves to the next coin.
- Pick stays at the same index because coins can be reused.
- Choose the minimum number of coins among both choices.

Time Complexity: Exponential, approximately O(2^(amount/minCoin + n))
in the worst case, where n is the number of coins. The recursion explores
different pick and skip combinations.

Space Complexity: O(amount/minCoin + n) for the recursion stack in the
deepest possible path.

Note: This is the basic recursive solution without memoization.
*/

class Solution {
    private long coinCount(int i, int[] coins, int amount) {
        if (i == coins.length) {
            if (amount == 0)
                return 0; //no more coins needed
            else
                return Integer.MAX_VALUE;// valid combination nhi mila
        }
        long skip = coinCount(i + 1, coins, amount);
        if (amount - coins[i] < 0)
            return skip;
            
        long pick = 1 + coinCount(i, coins, amount - coins[i]);

        return Math.min(skip, pick);

    }

    public int coinChange(int[] coins, int amount) {
        int ans = (int) coinCount(0, coins, amount);

        if (ans == Integer.MAX_VALUE)
            return -1;

        return ans;
    }
}
