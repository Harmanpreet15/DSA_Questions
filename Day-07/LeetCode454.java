// ----------------LEETCODE 454 : 4SumII------------------

import java.util.*;

public class LeetCode454 {

    public static int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num1 : nums1){
            for(int num2 : nums2){
                int sum = num1+num2;
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        int count = 0;

        for(int num3 : nums3){
            for(int num4 : nums4){
                int sum = num3 + num4;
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

        System.out.println(fourSumCount(nums1, nums2, nums3, nums4));
    }
}
