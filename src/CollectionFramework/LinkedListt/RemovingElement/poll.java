package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class poll{
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing first element
        System.out.println(list.poll());

        // Printing updated list
        System.out.println(list);
    }
    //The poll() method removes and returns the first element.

    //poll() removes the first element (10).



    //It also returns the removed element.



    //That's why the first output is 10.
}