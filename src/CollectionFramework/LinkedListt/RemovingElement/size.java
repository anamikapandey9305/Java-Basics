package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;
//The size() method returns the total number of elements present in a LinkedList.

public class size {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Getting total number of elements
        System.out.println(list.size());
    }
}