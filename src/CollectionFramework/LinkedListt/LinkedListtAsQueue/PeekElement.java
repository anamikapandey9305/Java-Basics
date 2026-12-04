package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class PeekElement {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Queue: " + queue);

        System.out.println("Front element: " + queue.peek()); //The peek() method returns the front element of the Queue without removing it.

        System.out.println("Queue after peek(): " + queue);

        // peek returns head of the queue returns null if the queue is empty
    }
}