package CollectionFramework.LinkedListt.LinkedListtAsQueue;

import java.util.Queue;
import java.util.LinkedList;

public class AddingElement {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();

        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println(queue);
        //The add() method inserts an element at the rear (end) of the Queue.

        //Insertion happens at the rear.



        //The first element is at the front.



        //Queue follows FIFO.
    }
}