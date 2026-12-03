package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

//The isEmpty() method checks whether the Queue contains any elements.

public class IsEmpty {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        System.out.println(queue.isEmpty()); // will give true

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println(queue.isEmpty());
    }

    //true → Queue is empty.
    //false → Queue contains elements.
}