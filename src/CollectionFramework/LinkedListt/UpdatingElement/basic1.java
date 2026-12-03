package CollectionFramework.LinkedListt.UpdatingElement;
import java.util.LinkedList;
import java.util.LinkedList.*;
//In LinkedList, we use the set() method to update an existing element.

public class basic1 {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Before: " + list);

        // Update index 1
        list.set(1, 100);

        System.out.println("After: " + list);
    }
    //Method	            Purpose
    //set(index, value):	Replaces an existing element at the given index
}
//set() updates an element.



//It does not add a new element.



//It does not change the size of the list.