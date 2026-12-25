/*
 * Problem: 3545. Minimum Deletions for At Most K Distinct Characters
 * Difficulty: Easy
 *
 * Intuition:
 * We need to reduce the number of distinct characters to at most k
 * using the minimum number of deletions.
 *
 * To minimize deletions, we should keep characters that occur
 * more frequently and delete characters that occur less frequently.
 *
 * Approach:
 *
 * 1. Count Character Frequencies:
 *    - Use a HashMap to store each character and its frequency.
 *    - Traverse the string and increase the frequency of each character.
 *
 * 2. Store and Sort Frequencies:
 *    - Store all frequency values in an ArrayList.
 *    - Sort the list in ascending order.
 *    - This places the least frequent characters first.
 *
 * 3. Calculate Characters to Remove:
 *    - The number of distinct characters is freq.size().
 *    - We can keep at most k distinct characters.
 *    - Therefore, the number of characters that must be removed is:
 *
 *          remove = freq.size() - k
 *
 * 4. Calculate Minimum Deletions:
 *    - Iterate through the first 'remove' frequencies.
 *    - Add these frequencies to deletions.
 *    - Since the frequencies are sorted in ascending order,
 *      deleting the least frequent characters minimizes the
 *      total number of deletions.
 *
 * 5. Return the Result:
 *    - Return the total number of deletions.
 *    - If distinct characters are already at most k,
 *      remove becomes zero or negative, and the loop does not execute.
 *
 * Why HashMap and Sorting?
 * - HashMap efficiently stores the frequency of each character.
 * - Sorting helps identify the least frequent characters,
 *   which should be deleted first to minimize deletions.
 *
 * Key Idea:
 * Keep the k most frequent distinct characters and delete
 * all occurrences of the remaining least frequent characters.
 *
 * Time Complexity:
 * - Frequency counting: O(n)
 * - Sorting frequencies: O(d log d)
 * - Deletion loop: O(d)
 * - Overall: O(n + d log d), where d is the number of distinct characters.
 *
 * Space Complexity:
 * - O(d) for the HashMap and frequency list.
 *
 * Since the string contains only lowercase English letters,
 * d is at most 26.
 */

class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map = new HashMap<>();
          
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int remove = freq.size()-k;

        int minDeletion = 0;

        for(int i=0; i<remove; i++){
            minDeletion += freq.get(i);
        }

        return minDeletion;
    }
}
