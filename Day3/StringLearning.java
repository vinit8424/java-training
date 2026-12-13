public class StringLearning {
    public static void main(String[] args) {
        String firstName = "Vinit";
        String course = new String("Java");
        System.out.println(firstName);
        System.out.println(course);
        System.out.println(firstName.length());
        System.out.println(firstName.charAt(0));
        System.out.println(firstName.toUpperCase());
        System.out.println(firstName.toLowerCase());
        System.out.println(firstName.substring(2));
        System.out.println(firstName.substring(1, 4));
        System.out.println(firstName.contains("av"));
        System.out.println(firstName.contains("Java"));
        System.out.println(firstName.equalsIgnoreCase("java"));
        System.out.println(firstName.trim());

        String a = new String("Java");
        String b = new String("Java");
        System.out.println(a == b); // false
        System.out.println(a.equals(b)); // true

    }
}
