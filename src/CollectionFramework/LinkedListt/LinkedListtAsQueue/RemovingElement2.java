package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class RemovingElement2 {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Before: " + queue);

        queue.poll(); //poll() also removes the front element of the Queue.

        System.out.println("After: " + queue);
    }
}