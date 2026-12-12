// ---------------------621. Task Scheduler---------------------

// It combines Greedy + HashMap + PriorityQueue (Max Heap).

import java.util.*;

public class LeetCode621 {
    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        for(char task : tasks){
            freq[task - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int count : freq){
            if(count > 0){
                pq.add(count);
            }
        }

        int interval = 0;

        while(!pq.isEmpty()){
            List<Integer> temp = new ArrayList<>();
            int cycle = n+1;
            int tasksEx = 0;

            for(int i=0; i<cycle; i++){
                if(!pq.isEmpty()){
                    int count = pq.poll();

                    count--;

                    if(count > 0){
                        temp.add(count);
                    }

                    tasksEx++;
                }
            }

            for(int count : temp){
                pq.add(count);
            }

            if(!pq.isEmpty()){
                interval += cycle;
            }else{
                interval += tasksEx;
            }

        }

        return interval;
    }

    public static void main(String[] args) {
        char[] tasks = {'A','A','A','B','B','B'};
        int n = 2;

        System.out.println(leastInterval(tasks, n));
    }
}
