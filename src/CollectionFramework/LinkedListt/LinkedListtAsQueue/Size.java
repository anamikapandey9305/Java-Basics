package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

//The size() method returns the total number of elements present in the Queue.

public class Size {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println("Queue: " + queue);

        System.out.println("Size: " + queue.size());

        queue.remove();

        System.out.println("After removing: " + queue);

        System.out.println("Updated size: " + queue.size());
    }
}