package Day6;

import java.io.IOException;

public class Checked {

    public static void readConfigFile(boolean simulateFailure) throws IOException {
        if (simulateFailure) {
            throw new IOException("Failed to read configuration file");
        }
        System.out.println("Configuration loaded successfully.");
    }

    public static void initializeApp(boolean simulateFailure) throws IOException {
        readConfigFile(simulateFailure);
    }

    public static void main(String[] args) {
        try {
            initializeApp(true);
        } catch (IOException e) {
            System.out.println("Handled IOException in main: " + e.getMessage());
        }
    }
}