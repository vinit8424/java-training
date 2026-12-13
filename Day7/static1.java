package Day7;

public class static1 {
    public static void main(String[] args) {
        students.showInstitute();
students a = new students(rollNo:101);
students b = new students(rollNo:102);

    }
}

class students {
    static String institude = "The Tech Forge Academy";
    innt rollNo;

    students(int rollNo) {
        this.rollNo = rollNo;
    }

    staticvoid showInstitute() {
        System.out.println("Institute:" + institude);
    }
}