public class EvenAndOdd {
    public static void main(String[] args) {
        //write a program to print even and odd number from 1 to 1000
        int i = 1;
        for (i=1; i<=100; i++) {
            if (i%2==0){
                System.out.println("even" +i);
            }
            else {
                System.out.println("odd" +i);
            }
        }
    }
}
