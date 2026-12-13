package Day6;

public class FinallyCleanupDemo {

    public static void processOperation(boolean shouldFail) {
        System.out.println("--- Starting operation (shouldFail = " + shouldFail + ") ---");
        try {
            System.out.println("Allocating resources and executing main logic...");
            if (shouldFail) {
                throw new RuntimeException("Simulated error during processing");
            }
            System.out.println("Main logic completed successfully.");
        } catch (RuntimeException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {

            System.out.println("Cleanup: Releasing resources and closing connections.");
        }
        System.out.println("Finished operation.\n");
    }

    public static void main(String[] args) {

        processOperation(false);

        processOperation(true);
    }
}