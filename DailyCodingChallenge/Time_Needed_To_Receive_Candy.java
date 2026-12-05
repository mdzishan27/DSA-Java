/*
Problem: Time Needed to Receive Candy
Difficulty: Medium

Intuition:
- There are two queues: adults and children. Bob is the last child in the children's queue.
- Every 5 minutes, the store distributes 12 candies, initially allocating 8 to children and 4 to adults.
- If one queue has fewer people than its allocated share, the unused candies are transferred to the other queue.
- We simulate each distribution until Bob receives his candy.

Approach: Greedy Simulation
1. Initialize time = 0 because the first bag is distributed immediately at time 0.
2. Set adults = numAdults and children = numChildren + 1 because Bob is also included in the children's queue.
3. Use a while loop while children > 0 because we only need to continue until Bob receives his candy.
4. Calculate childrenReceive = Math.min(children, 8) because at most 8 candies are initially allocated to children.
5. Calculate adultReceive = Math.min(adults, 4) because at most 4 candies are initially allocated to adults.
6. Calculate remainingCandies = 12 - (childrenReceive + adultReceive) to find the number of unused candies.
7. If some candies remain:
   - If more children are waiting than their initial allocation, transfer the remaining candies to the children's queue.
   - Otherwise, if more adults are waiting than their initial allocation, transfer the remaining candies to the adults' queue.
8. Subtract childrenReceive and adultReceive from their respective queues because those people have received their candies and left the queues.
9. Check whether children == 0. If it is, return the current time because Bob has received his candy.
10. Otherwise, increase time by 5 because the next bag will be distributed after another 5 minutes.
11. Repeat the process until Bob receives his candy.

Why Simulation?
- The distribution changes depending on the number of people remaining in both queues.
- Simulating each bag helps us handle the initial allocation and redistribution of unused candies correctly.
- We stop as soon as the children's queue becomes empty because Bob is the last child in that queue.

Key Idea:
- Start with 8 candies for children and 4 for adults.
- Redistribute unused candies to the queue that still has people waiting.
- Update both queue sizes after every distribution.
- Increase time by 5 only when Bob has not received his candy yet.

Time Complexity: O(numChildren)
- Each iteration distributes candies to at least 8 children whenever the queue has more than 8 children remaining.
- Therefore, the number of iterations is proportional to the number of children.

Space Complexity: O(1)
- Only a few variables are used to track the remaining people, candy distribution, and time.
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
