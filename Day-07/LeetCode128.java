// ---------------LeetCode 128 : Longest Consecutive Sequence-------------------

// HashSet + Array question
// We do not sort first because it takes O(nlogn) and we have to solve it in O(n)

import java.util.*;

public class LeetCode128 {
    public static int longestConsecutive(int[] nums){
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }

        int longest = 0;

        for(int num : set){
            if(!set.contains(num-1)){
                int currentNum = num;
                int count = 1;

                while(set.contains(currentNum+1)){
                    currentNum++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        int[] nums = {100,4,200,1,3,2};
        System.out.println(longestConsecutive(nums));

    }
}
