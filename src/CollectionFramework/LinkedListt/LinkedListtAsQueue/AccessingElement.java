package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class AccessingElement {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);

        System.out.println("Queue: " + queue);

        System.out.println("Front element: " + queue.element());

        System.out.println("Queue after element(): " + queue);
    }

 /* Returns the first element.



Does not remove the element.



If Queue is empty, it throws NoSuchElementException.*/
}