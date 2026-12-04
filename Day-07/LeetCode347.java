// ----------------LeetCode 347 : Top K Frequent Elements---------------------

// HashMap + Heap (Priority Queue)


import java.util.*;

public class LeetCode347 {
    public static int[] topKFrequent(int[] nums, int k){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> map.get(a) - map.get(b)
        );

        for(int num : map.keySet()){
            pq.offer(num);

            if(pq.size() > k){
                pq.poll();
            }
        }

        int[] res = new int[k];

        for(int i=0; i<k; i++){
            res[i] = pq.poll();
        }

        return res;

    }

    public static void main(String[] args) {
        int[] nums = {1,2,1,2,1,2,3,1,3,2};
        int k = 2;

        System.out.println(Arrays.toString(topKFrequent(nums, k)));
    }
}
