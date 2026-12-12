// -----------------LeetCode 973 : K Closest Points to Origin---------------------


import java.util.*;

public class LeetCode973 {
    private static int distance(int[] point){
        int x = point[0];
        int y = point[1];

        return x*x + y*y;
    }

    public static int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(distance(b), distance(a))
        );

        for(int[] point : points){
            pq.add(point);

            if(pq.size() > k){
                pq.poll();
            }
        }

        int[][] result = new int[k][2];

        for(int i=0; i<k; i++){
            result[i] = pq.poll();
        }

        return result;
    }

    public static void main(String[] args) {
        int[][] points = {{1,3},{-2,2}};
        int k = 1;

        System.out.println(Arrays.deepToString(kClosest(points, k)));
    }
}
