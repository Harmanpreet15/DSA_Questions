// ------------------------LeetCode 295 : Find Median from Data Stream---------------------------

import java.util.*;

class MedianFinder {

    PriorityQueue<Integer> small; 
    PriorityQueue<Integer> large; 

    public MedianFinder(){
        small = new PriorityQueue<>(Collections.reverseOrder());
        large = new PriorityQueue<>();
    }

    public void addNum(int num){
        small.add(num);
        large.add(small.poll());

        if(small.size() < large.size()){
            small.add(large.poll());
        }
    }

    public double findMedian() {
        if(small.size() > large.size()){
            return small.peek();
        }

        return ((double)small.peek()+large.peek())/2;

    }
}

public class LeetCode295 {
    public static void main(String[] args) {

        MedianFinder obj = new MedianFinder();

        obj.addNum(5);
        obj.addNum(10);
        System.out.println("Median: " + obj.findMedian());

        obj.addNum(15);
        System.out.println("Median: " + obj.findMedian());

        obj.addNum(20);
        System.out.println("Median: " + obj.findMedian());

        obj.addNum(25);
        System.out.println("Median: " + obj.findMedian());
    }
}
