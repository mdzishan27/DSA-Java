
/*
Problem: 3360. Stone Removal Game
Difficulty: Easy

Intuition:
- Alice starts by removing exactly 10 stones.
- On every subsequent turn, the current player must remove
  exactly 1 fewer stone than the previous move.
- Players alternate turns.
- The player who cannot remove the required number of stones loses.
- We can simulate the game turn by turn to determine whether Alice wins.

Approach:
1. Initialize three variables:
   - stones = n (total remaining stones).
   - remove = 10 (stones to remove on the first turn).
   - aliceTurn = true (Alice plays first).

2. Use a while loop to simulate the game.

3. Check whether the current player has enough stones:
   - If stones < remove, the current player cannot make a move.
   - If it is Alice's turn, return false.
   - If it is Bob's turn, return true.
   - We use !aliceTurn to determine whether Alice wins.

4. If the current player can make a move:
   - Subtract remove from stones.
   - Decrease remove by 1 for the next turn.
   - Toggle aliceTurn to switch between Alice and Bob.

5. Continue until one player cannot make a move.

Why Simulation?
- The removal count follows a fixed decreasing sequence:
  10, 9, 8, 7, ..., 1.
- Simulating each turn directly makes it easy to track
  the remaining stones and determine the winner.

Key Idea:
- The player who cannot remove the required number of stones loses.
- The winner depends on whose turn it is when the remaining
  stones become insufficient.

Time Complexity: O(1)
- At most 10 moves are possible because the removal count
  decreases from 10 to 1.

Space Complexity: O(1)
- Only three variables are used, regardless of the input size.
*/

class Solution {
    public boolean canAliceWin(int n) {
       int stones = n;
       int remove = 10;

       boolean aliceTurn = true;

       while(true){
           if(stones < remove) return !aliceTurn;
        
           stones -= remove;

           remove--;

           aliceTurn = !aliceTurn;;
        }

       
    }
}
