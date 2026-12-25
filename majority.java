public class majority {
    public static int majorityElement(int[] nums) {
        int count = 0;
        int count1 = 0;
        int count3 = 0;

        for (int i = 0; i < nums.length; i++) {
            count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }

            if (count > nums.length / 2) {
                return nums[i];
            }

            if (count1 < count) {
                count3 = nums[i];
                count1 = count;
            }
        }

        return count3;
    }

    public static void main(String[] args) {
        int nums[] = { 1, 1, 1, 2, 2, 3, 3, 3, 3 };
        System.out.println(majorityElement(nums));
    }
}