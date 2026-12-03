package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class RemovingElement {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println("Before removing: " + queue);

        queue.remove(); //Because Queue follows FIFO (First In, First Out). so first element is removed
        queue.remove();

        System.out.println("After removing: " + queue);
    }

    //remove() checks the front element.



    //The front element is 10.



    //It removes 10.



    //Now 20 becomes the front element.

}