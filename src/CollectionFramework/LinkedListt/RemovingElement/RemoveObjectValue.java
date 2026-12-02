package CollectionFramework.LinkedListt.RemovingElement;

import java.util.LinkedList;

public class RemoveObjectValue {
    //This method removes an element by its actual value, not by its index.
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Removing value 30
        list.remove(Integer.valueOf(30));

        System.out.println(list);
    }
}