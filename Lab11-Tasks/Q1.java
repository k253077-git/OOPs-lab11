import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        System.out.println("Enter 5 elements:");
        for (int i = 0; i < 5; i++) {
            list.add(sc.nextLine());
        }

        File file = new File("Ques1.txt");
        file.createNewFile();

        // Write to file
        BufferedWriter bw = new BufferedWriter(new FileWriter(file));
        for (String item : list) {
            bw.write(item);
            bw.newLine();
        }
        bw.close();
        System.out.println("\nData written successfully.");

        // Read from file
        BufferedReader reader = new BufferedReader(new FileReader(file));
        String line;

        System.out.println("\nReading from file:");
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();

        if (file.delete()) {
            System.out.println("\nFile deleted successfully.");
        } else {
            System.out.println("\nFailed to delete file.");
        }

       sc.close();
    }
}