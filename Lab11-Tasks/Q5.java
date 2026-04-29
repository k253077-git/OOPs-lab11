import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);

        // Create file
        File file = new File("Confidential.txt");
        file.createNewFile();

        //
        System.out.print("Enter designation (Faculty/Student): ");
        String designation = sc.nextLine();

        file.setReadable(false);
        file.setWritable(false);  // reset
        file.setExecutable(false);

        if (designation.equals("Faculty")) {
            file.setReadable(true);
            file.setWritable(true);
            file.setExecutable(true);
        }
        else if (designation.equalsIgnoreCase("Student")) {
            file.setReadable(true);
        }
        else {
            System.out.println("Invalid designation!");
            return;
        }
        System.out.println("Rights: ");
        System.out.println("Readable: " + file.canRead());
        System.out.println("Writable: " + file.canWrite());
        System.out.println("Executable: " + file.canExecute());

        sc.close();
    }
}