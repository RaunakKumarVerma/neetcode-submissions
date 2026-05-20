class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;
        
                                                                                        // Loop up to n to handle the remaining elements in the stack using a virtual 0-height bar
        for (int i = 0; i <= n; i++) {
                                                                                        // Use 0 as the height for the virtual bar at index n
            int currentHeight = (i == n) ? 0 : heights[i];
            
                                                                                        // Maintain monotonic increasing property of the stack
            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                                                                                                 // If stack is empty, the popped bar was the shortest so far, extending from index 0 to i
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        
        return maxArea;
        
    }
}
