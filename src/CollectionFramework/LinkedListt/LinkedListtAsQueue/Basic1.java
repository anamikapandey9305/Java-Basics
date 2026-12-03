package CollectionFramework.LinkedListt.LinkedListtAsQueue;
import java.util.Queue;
import java.util.LinkedList;

public class Basic1 {
    public static void main(String args[]) {

        Queue<Integer> queue = new LinkedList<>();


        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(40);
        System.out.println(queue);


        //Queue<Integer> → We are creating a Queue that stores integers.



        //new LinkedList<>() → LinkedList is providing the implementation of Queue.


    }
}
