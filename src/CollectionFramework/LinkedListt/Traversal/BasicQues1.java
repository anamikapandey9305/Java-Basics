package CollectionFramework.LinkedListt.Traversal;
import java.util.Iterator;
import java.util.LinkedList;


public class BasicQues1 {
    public static void main(String[]args){
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);

        Iterator<Integer> it = list.iterator();

        System.out.println(it.hasNext()); // true bcz element is available

        System.out.println(it.next()); // 10 ( iterator moves forward)
        System.out.println(it.hasNext()); // true bcz 20 is available
        System.out.println(it.next()); // The Iterator has already retrieved 10.



       // The next next() retrieves 20.



        //Now no elements remain, so hasNext() returns false.
        System.out.println(it.hasNext());

    }
}
