public class grade {
    public static void main(String[] args) {
        int M = 55;

        if (M >= 90 && M <= 100) {
            System.out.println("GradeA+");
        } else if (M >= 70) {
            System.out.println("Grade B");
        } else if (M >= 60) {
            System.out.println("fail");
        } else {
            System.err.println("Already Fail");
        }

    }
}
