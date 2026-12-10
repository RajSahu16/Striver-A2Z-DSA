
public class Secondlargest {

    public static int secondLargest(int[] nums) {

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] > largest) {
                second = largest;
                largest = nums[i];
            } else if (nums[i] > second && nums[i] != largest) {
                second = nums[i];
            }
        }

        if (second == Integer.MIN_VALUE) {
            return -1;
        }

        return second;
    }

    public static void main(String[] args) {
        int[] nums = { 8, 8, 7, 6, 5 };

        System.out.println(secondLargest(nums));
    }
}
