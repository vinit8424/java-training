package Day7;

import java.util.HashSet;
import java.util.Set;

public class SetAndHashSet {
    public static void main(String[] args) {
        Set<String> courses = new HashSet<>();
        System.out.println("java");
        System.out.println("python");
        System.out.println("Java");
        System.out.println("Set:" + courses);
        System.out.println("Contains Java?" + courses.contains("java"));
        System.out.println("Count:" + courses.size());
    }
}
