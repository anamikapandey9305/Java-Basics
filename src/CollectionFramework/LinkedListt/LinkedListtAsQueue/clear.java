package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class clear {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println("Before clear: " + queue);

        queue.clear();

        System.out.println("After clear: " + queue);

        System.out.println("Is Queue empty? " + queue.isEmpty());
    }
}