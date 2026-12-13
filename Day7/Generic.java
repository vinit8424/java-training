package Day7;

import java.util.ArrayList;
import java.util.List;

public class Generic {
    public static void main(String[] args) {
        List<String> name = new ArrayList<>();

        name.add("Asha");
        name.add("Rahul");
        name.add("Meera");
        name.add("Asha");

        System.out.println("name");
        System.out.println("First: " + name.get(0));
        System.out.println("Size :" + name.size());

        name.set(1, "Rohan");
        name.remove("Meera");
        System.out.println("name");
        System.out.println("Has Asha" + name.contains("Asha"));

    }
}
