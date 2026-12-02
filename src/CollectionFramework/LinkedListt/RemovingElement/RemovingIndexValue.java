package CollectionFramework.LinkedListt.RemovingElement;
import java.util.LinkedList;
//This method removes an element using its index.

public class RemovingIndexValue {
    public static void main(String args[]) {
        LinkedList<Integer> list = new LinkedList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        // Removing element at index 1
        list.remove(1);

        System.out.println(list); // will print after removing index 1


    }
}
