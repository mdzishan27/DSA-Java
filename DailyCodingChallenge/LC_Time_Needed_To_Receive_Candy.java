

/*
Problem: Time Needed to Receive Candy
Difficulty: Medium

Intuition:
- There are two queues: adults and children.
- Bob is the last child in the children's queue, so we include him by adding 1 to numChildren.
- Every 5 minutes, 12 candies are distributed: initially 8 to children and 4 to adults.
- If either queue has fewer people than its allocated candies, the remaining candies are transferred to the other queue.
- We simulate the distribution until Bob receives his candy.

Approach: Greedy Simulation
1. Initialize time = 0 because the first bag is distributed immediately.
2. Initialize adults = numAdults and children = numChildren + 1 because Bob is also part of the children's queue.
3. Run a while loop while children > 0 because we only need to track until Bob receives his candy.
4. Calculate childrenReceive = Math.min(children, 8) to distribute up to 8 candies to children.
5. Calculate adultReceive = Math.min(adults, 4) to distribute up to 4 candies to adults.
6. Calculate remainingCandies = 12 - (childrenReceive + adultReceive) to find unused candies.
7. If candies remain:
   - If more children are waiting, transfer the remaining candies to the children's queue.
   - Otherwise, if more adults are waiting, transfer the remaining candies to the adults' queue.
8. Subtract the number of candies distributed from both queue sizes because those people leave after receiving their candy.
9. If children == 0, return the current time because Bob has received his candy.
10. Otherwise, increase time by 5 because the next bag is distributed after 5 minutes.
11. Repeat until Bob receives his candy.

Why Simulation?
- The number of people in each queue changes after every distribution.
- The number of unused candies also changes depending on the remaining people.
- Simulating each distribution helps us handle the allocation and redistribution correctly.

Key Idea:
- Initially distribute 8 candies to children and 4 to adults.
- Transfer unused candies to the other queue.
- Update the remaining people after every distribution.
- Stop when the children's queue becomes empty because Bob is the last child.

Time Complexity: O(numChildren)
- In each iteration, at least one child receives a candy.
- The loop runs until all children, including Bob, receive their candies.

Space Complexity: O(1)
- Only a fixed number of variables are used for simulation.
*/


class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;

        int adults = numAdults;
        int children = numChildren + 1;

        while(children > 0) {
            int childrenReceive = Math.min(children, 8);
            int adultReceive = Math.min(adults, 4);

            int remainingCandies = 12 - (childrenReceive + adultReceive);

            if (remainingCandies > 0) {
                if (children > childrenReceive) {
                    childrenReceive += Math.min(children - childrenReceive, remainingCandies);
                }

                else if (adults > adultReceive) {
                    adultReceive += Math.min(adults - adultReceive, remainingCandies);
                }
            }

            children -= childrenReceive;
            adults -= adultReceive;

            if(children == 0)  return time;

            time += 5;

        }

        return time;
    }
}
