package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class AddingElement2 {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);

        System.out.println(queue);

        //The offer() method is used to insert an element at the rear (end) of the Queue.

        //It is similar to add().
    }
}