import java.util.*;

public class FindMedianfromDataStream {

    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;

    public FindMedianfromDataStream() {
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {

        maxHeap.add(num);
        minHeap.add(maxHeap.poll());

        if (maxHeap.size() < minHeap.size()) {
            maxHeap.add(minHeap.poll());
        }
    }

    public double findMedian() {

        if (maxHeap.size() > minHeap.size()) {
            return maxHeap.peek();
        }

        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }

    public static void main(String[] args) {

        FindMedianfromDataStream obj = new FindMedianfromDataStream();

        obj.addNum(1);
        obj.addNum(2);

        System.out.println(obj.findMedian()); // 1.5

        obj.addNum(3);

        System.out.println(obj.findMedian()); // 2.0
    }
}