package CollectionFramework.LinkedListt.Traversal;

import java.util.LinkedList;
import java.util.ListIterator;

public class pracques5 {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        ListIterator<Integer> itr = list.listIterator();

        System.out.println(itr.nextIndex());
        System.out.println(itr.previousIndex());

        itr.next();

        System.out.println(itr.nextIndex());
        System.out.println(itr.previousIndex());

       // - nextIndex() tells you the next element's index.
         //       - previousIndex() tells you the previous element's index.
          //      - At the beginning, previousIndex() returns -1.
    }
}