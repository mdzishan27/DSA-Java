/*
Problem: 0/1 Knapsack
Approach 1: Basic Recursion

Intuition:
- We are given weights and values of items and a bag with capacity C.
- For every item, we have two choices: either pick the item or skip it.
- We need to find the maximum profit without exceeding the bag capacity.
- Since each item can be selected only once, we use recursion to explore both choices.

Approach: Recursion
1. Start from index 0 and consider each item one by one.
2. Base Case: If i == wt.length, all items have been considered, so return 0.
3. Calculate skip by moving to the next item without selecting the current item.
4. If the current item's weight is greater than the remaining capacity C, we cannot pick it, so return skip.
5. Otherwise, calculate pick by adding the current item's value and recursively solving for the next item with reduced capacity (C - wt[i]).
6. Return Math.max(skip, pick) because we want the maximum possible profit from both choices.

Why Recursion?
- Every item gives us two possible choices: pick or skip.
- We explore both choices and compare their profits to find the maximum value.
- Moving to i + 1 ensures that an item is never selected more than once.

Key Idea:
- Pick: Add the current item's value and reduce the remaining capacity.
- Skip: Move to the next item without changing the capacity.
- Choose the option that gives the maximum profit.

Time Complexity: O(2^n)
- For every item, we explore two possible choices: pick and skip.
- In the worst case, the recursion explores an exponential number of possibilities.

Space Complexity: O(n)
- The recursion stack can go up to n calls deep, where n is the number of items.
*/

package DP;

public class Knapsack {

    public static int profit(int i,int[] wt,int[] val,int C){
        if(i == wt.length) return 0;
        int skip = profit(i+1,wt,val,C);
        if(wt[i] > C) return skip;
        int pick = val[i] + profit(i+1,wt,val,C-wt[i]);
        return Math.max(skip,pick);
    }
    public static void main(String[] args) {
        int[] wt = {1,2,8,10};
        int[] val = {5,3,9,16};
        int C = 8;

        System.out.println(profit(0,wt,val,C));
    }
}
