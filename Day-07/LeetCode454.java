import java.util.*;

public class LeetCode454 {

    public static int fourSumCount(int[] nums1, int[] nums2,
                                   int[] nums3, int[] nums4) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store all possible sums of nums1 and nums2
        for (int a : nums1) {
            for (int b : nums2) {

                int sum = a + b;

                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        // Step 2: Find opposite sums using nums3 and nums4
        int count = 0;

        for (int c : nums3) {
            for (int d : nums4) {

                int sum = c + d;

                count += map.getOrDefault(-sum, 0);
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] nums1 = {1, 2};
        int[] nums2 = {-2, -1};
        int[] nums3 = {-1, 2};
        int[] nums4 = {0, 2};

        int result = fourSumCount(nums1, nums2, nums3, nums4);

        System.out.println("Number of valid combinations: " + result);
    }
}
