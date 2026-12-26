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



/*
 * Problem: 3545. Minimum Deletions for At Most K Distinct Characters
 * Difficulty: Easy
 *
 * Intuition:
 * We need to reduce the number of distinct characters to at most k
 * with the minimum number of deletions.
 *
 * To minimize deletions, we should keep the characters that occur
 * most frequently and delete the characters that occur least frequently.
 *
 * Approach:
 *
 * 1. Create a Frequency Array:
 *    - Since the string contains only lowercase English letters,
 *      create an integer array of size 26.
 *    - Use s.charAt(i) - 'a' to convert each character into
 *      an index from 0 to 25.
 *    - Increase the frequency at that index.
 *
 * 2. Sort the Frequency Array:
 *    - Sort the array using Arrays.sort().
 *    - This arranges frequencies in ascending order.
 *    - Zero values appear first, followed by positive frequencies
 *      from smallest to largest.
 *
 * 3. Count Distinct Characters:
 *    - Traverse the frequency array.
 *    - Every frequency greater than zero represents a distinct character.
 *    - Count these values to get the total number of distinct characters.
 *
 * 4. Calculate Characters to Remove:
 *    - We can keep at most k distinct characters.
 *    - Therefore, the number of characters that must be removed is:
 *
 *          remove = distinct - k
 *
 * 5. Calculate Minimum Deletions:
 *    - Traverse the sorted frequency array.
 *    - Skip zero frequencies because they represent characters
 *      that are not present in the string.
 *    - Add the smallest positive frequencies to deletions.
 *    - Decrease remove after deleting each distinct character.
 *    - Stop when remove becomes zero.
 *
 * 6. Return the Result:
 *    - Return the total number of deletions required.
 *    - If distinct characters are already at most k,
 *      no deletions are needed.
 *
 * Why Frequency Array and Sorting?
 * - A frequency array is efficient because only 26 lowercase
 *   English letters are possible.
 * - Sorting helps identify the least frequent characters.
 * - Removing the least frequent characters minimizes deletions.
 *
 * Key Idea:
 * Keep the k most frequent distinct characters and delete all
 * occurrences of the remaining least frequent characters.
 *
 * Time Complexity:
 * - Frequency counting: O(n)
 * - Sorting: O(26 log 26)
 * - Counting distinct characters: O(26)
 * - Calculating deletions: O(26)
 * - Overall: O(n + 26 log 26), effectively O(n).
 *
 * Space Complexity:
 * - O(26) for the frequency array, effectively O(1).
 */
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for(int i=0 ; i<s.length(); i++){
            freq[s.charAt(i) - 'a']++;
            
        }

        Arrays.sort(freq);

        int distinct = 0;
        for(int f : freq){
            if(f > 0) distinct++;
        }

        int remove = distinct - k;
        int deletions = 0;

        for(int f : freq){
            if(remove <= 0) break;

            if(f>0) {
                deletions += f;
                remove--;
            }
        }
        

        return deletions;
    }
}
