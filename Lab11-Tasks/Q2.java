import java.util.*;
import java.io.*;

public class Q2 {
    public static void main() throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student full name: ");
        String name = sc.nextLine();

        System.out.print("Enter student ID: ");
        String id = sc.nextLine();

        // File with student's name
        File file = new File( "umar.txt");
        file.createNewFile();

        // 2. Input PF marks
        System.out.print("Enter PF Theory marks: ");
        int pfTheory = sc.nextInt();

        System.out.print("Enter PF Lab marks: ");
        int pfLab = sc.nextInt();
        sc.nextLine();

        // 3. Course registration
        ArrayList<String> courses = new ArrayList<>();
        int totalCredits = 0;
        final int MAX_CREDITS = 15;

        System.out.println("\nEnter courses (type 'done' to stop):");

        while (true) {
            System.out.print("Enter course name: ");
            String course = sc.nextLine();

            if (course.equalsIgnoreCase("done")) {
                break;
            }

            if ((course.equalsIgnoreCase("OOP Theory") ||
                    course.equalsIgnoreCase("OOP Lab"))) {

                if (pfTheory >= 50 && pfLab >= 50) {
                    if (totalCredits + 3 <= MAX_CREDITS) {
                        courses.add(course);
                        totalCredits += 3;
                    } else {
                        System.out.println("Credit limit exceeded!");
                    }
                } else {
                    System.out.println("Cannot register OOP. PF not cleared.");
                }

            } else {
                // Normal course
                if (totalCredits + 3 <= MAX_CREDITS) {
                    courses.add(course);
                    totalCredits += 3;
                } else {
                    System.out.println("Credit limit exceeded!");
                }
            }
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(file));

        bw.write("Student Name: " + name);
        bw.newLine();
        bw.write("Student ID: " + id);
        bw.newLine();
        bw.write("Registered Courses:");
        bw.newLine();

        for (String c : courses) {
            bw.write("- " + c);
            bw.newLine();
        }
        bw.write("Total Credit Hours: " + totalCredits);
        bw.newLine();

        bw.close();
        System.out.println("\nData written to file successfully.");

        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        System.out.println("\n--- File Content ---");
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
        sc.close();

    }
}
