import java.util.Arrays; // Needed for Arrays.sort()

class Solutions {
    // This is the original LeetCode function
    public boolean check(int[] nums) {
        int size = nums.length;
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        
        for (int rotationOffset = 0; rotationOffset < size; rotationOffset++) {
            boolean isMatch = true;
            for (int index = 0; index < size; index++) {
                if (nums[(rotationOffset + index) % size] != sortedNums[index]) {
                    isMatch = false;
                    break;
                }
            }
            if (isMatch) {
                return true;
            }
        }
        return false;
    }

    // Add this main method to run and test your code locally in VS Code
    public static void main(String[] args) {
        Solutions solver = new Solutions();

        // Test Case 1: [3, 4, 5, 1, 2] -> Should return true (It's [1,2,3,4,5] rotated)
        int[] test1 = {3, 4, 5, 1, 2};
        System.out.println("Test 1 Result: " + solver.check(test1)); 

        // Test Case 2: [2, 1, 3, 4] -> Should return false
        int[] test2 = {2, 1, 3, 4};
        System.out.println("Test 2 Result: " + solver.check(test2));
    }
}