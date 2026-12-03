

/*
Problem: Min Stack (LeetCode 155)
Difficulty: Medium

Intuition:
- We need to implement a stack that supports push, pop, top, and getMin operations in O(1) time.
- Instead of maintaining a separate stack for minimum values, we can store the difference between each pushed value and the current minimum.
- This helps us identify when a new minimum is inserted and restore the previous minimum when that element is removed.

Approach: Stack + Encoded Difference
1. Create a Stack of Long type to store encoded differences because the difference between two integer values may exceed the int range.
2. Maintain a variable min to keep track of the current minimum element.
3. During push():
   - If the stack is empty, push 0 because the first element itself becomes the minimum, and update min with that value.
   - Otherwise, calculate the difference (val - min) and push it into the stack.
   - If the difference is negative, update min to the current value because a new minimum has been inserted.
4. During pop():
   - Remove the top encoded difference from the stack.
   - If the difference is negative, it means the removed element was the current minimum.
   - Restore the previous minimum using min = min - diff.
5. During top():
   - Check the top encoded difference.
   - If it is negative, return min because the top element itself is the current minimum.
   - Otherwise, return min + diff to reconstruct the original element.
6. During getMin(), simply return min because it always stores the current minimum element.

Why Encoded Difference?
- Instead of storing actual values, we store differences between elements and the current minimum.
- A negative difference indicates that a new minimum was inserted.
- This negative difference also helps us restore the previous minimum when the current minimum is popped.

Key Idea:
- Store val - min instead of the actual value.
- A negative difference indicates a new minimum.
- Restore the previous minimum when a negative difference is removed.
- Reconstruct the original element during top() using min + diff.

Time Complexity: O(1) for each operation
- push(), pop(), top(), and getMin() perform only constant-time operations.

Space Complexity: O(n)
- The stack stores one encoded value for each pushed element.
- No additional stack is required to maintain the minimum.
*/


class MinStack {
    Stack<Long> st = new Stack<>();
    long min = -1;

    public MinStack() {
        st = new Stack<>();
        min = Long.MAX_VALUE;
    }
    
    public void push(int val) {
        if(st.size() == 0){
            st.push(0L);
            min = (long)val;
            return;
        }

       st.push((long) val - min);

        if(val < min){
            min = (long)val;
        }


        
    } 

    public void pop() {
        if(st.size() == 0)  return;
        
        long diff = st.pop();

        if(diff < 0){
            min = min - diff;
        }

       
    }
    
    public int top() {
       long peek = st.peek();
        if(peek < 0){
            return (int)min;
        }
        else return (int)(min+peek);
    }
    
    public int getMin() {
        return (int)min;
    }
}

