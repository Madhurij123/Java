
import java.util.ArrayList;

public class CollectionG<T> {

    void display(T a, T b) {

        ArrayList<T> list = new ArrayList<T>();

        list.add(a);
        list.add(b);

        for (T e : list) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

        CollectionG<String> obj = new CollectionG<String>();

        obj.display("Java", "Python");
    }
}
