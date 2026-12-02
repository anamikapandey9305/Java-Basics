package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class clear {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing all elements
        list.clear();
        //The clear() method removes all elements from a LinkedList.

        System.out.println(list);
    }
}