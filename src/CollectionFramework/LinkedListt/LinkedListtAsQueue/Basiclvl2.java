package CollectionFramework.LinkedListt.LinkedListtAsQueue;
import java.util.LinkedList;

import java.util.Queue;

public class Basiclvl2 {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        // Adding elements
        q.add(10);
        q.add(20);
        q.offer(30);
        q.offer(40);

        System.out.println(q);

        // Removing elements
        q.remove();

        System.out.println(q);

        // Checking front element
        System.out.println(q.peek());

        // Checking size
        System.out.println(q.size());

        // Checking empty
        System.out.println(q.isEmpty());
    }
}