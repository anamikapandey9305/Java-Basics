package CollectionFramework.LinkedListt.Traversal;
import java.util.LinkedList;
import java.util.Iterator;

//Humein traversal karte time 30 remove karna hai.

public class RemovingElement {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        // Create Iterator
        Iterator<Integer> it = list.iterator();


        // traverse
        while(it.hasNext()){
            int num = it.next();

            // check if element is 30
            if(num==30){

                //remove current element safely

                it.remove();

            }






        }
        //print updated LinkedList

        System.out.println("After removing 30: "+ list);

        //hasNext() – check karta hai ki next element available hai ya nahi.



        //next() – next element return karta hai.



        //remove() – Iterator ke through last returned element ko remove karta hai





    }
}
