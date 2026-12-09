import java.util.*;

public class Linear {
    public static int linearSearch(int nums[], int target) {
        // Your code goes here
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                // System.out.println();
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = { 2, 3, 5, 8, 6 };
        int target = 7;
        System.out.println(linearSearch(nums, target));
    }
}
