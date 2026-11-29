package CollectionFramework.LinkedListt.Traversal;
import java.util.LinkedList;
import java.util.Iterator;


public class BasicQues2 {
    public static void main(String args[]) {

        LinkedList<Integer> list = new LinkedList<>();

         // Add elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);

        Iterator<Integer> it = list.descendingIterator();

        // traaverse the linkedlist in reverse order


        while(it.hasNext()){
            int num = it.next(); // returns the next element in reverse order

            System.out.println(num);
        }








    }
}

