import java.util.*;

class login<T,V>{
    private T username;
    private V password;;

     public login(T username, V password) {
        this.username = username;
        this.password = password;
    }

    // Method to validate login
    public boolean validate(T user, V pass) {
        return username.equals(user) && password.equals(pass);
    }
}

public class Q3 {
    public static void main() {
        Scanner sc = new Scanner(System.in);

        login<String, String> obj = new login<>("umar", "0305");

        System.out.print("Enter username: ");
        String inputUser = sc.nextLine();

        System.out.print("Enter password: ");
        String inputPass = sc.nextLine();

        if (obj.validate(inputUser, inputPass)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println(" Program terminated.");
            System.exit(0); // terminate program
        }
        sc.close();
    }
}
