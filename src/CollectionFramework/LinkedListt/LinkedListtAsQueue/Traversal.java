package CollectionFramework.LinkedListt.LinkedListtAsQueue;
import java.util.LinkedList;
import java.util.Queue;

public class Traversal {
    public static void main(String[] args) {

        // Creating Queue using LinkedList
        Queue<Integer> q = new LinkedList<>();

        // Adding elements to Queue
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);

        // Traversing Queue using for-each loop
        for(Integer x : q) {

            // Printing each element
            System.out.println(x);
        }
    }
}