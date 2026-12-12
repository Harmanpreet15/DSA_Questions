// ------------------------LeetCode 295 : Find Median from Data Stream---------------------------

// Whenever we have to find the median try using two priority queue one in reverse order and another in strainght order

// if first list is bigger simply return its peek value
// else if both have same size , then return the median of both lists peek value;


import java.util.*;

class MedianFinder{

    PriorityQueue<Integer> pq1; 
    PriorityQueue<Integer> pq2; 

    public MedianFinder(){
        pq1 = new PriorityQueue<>(Collections.reverseOrder());
        pq2 = new PriorityQueue<>();
    }

    public void addNum(int num){
        pq1.add(num);
        pq2.add(pq1.poll());

        if(pq1.size() < pq2.size()){
            pq1.add(pq2.poll());
        }
    }

    public double findMedian(){
        if(pq1.size() > pq2.size()){
            return pq1.peek();
        }

        return ((double)pq1.peek()+pq2.peek())/2;

    }
}

public class LeetCode295{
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
