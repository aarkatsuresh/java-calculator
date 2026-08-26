import java.util.*;

public class Collection {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Suresh");
        names.add("Rahul");
        names.add("John");

        System.out.println(names);

        // Iterate
        for (String name : names) {
            System.out.println(name);
        }
    }
}