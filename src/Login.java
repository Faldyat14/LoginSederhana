import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String usernameBenar = "admin";
        String passwordBenar = "12345";

        System.out.print("Masukkan username: ");
        String username = input.nextLine();

        System.out.print("Masukkan password: ");
        String password = input.nextLine();

        if (username.equals(usernameBenar) && password.equals(passwordBenar)) {
            System.out.println("Login berhasil!");
        } else {
            System.out.println("Username atau password salah.");
        }
    }
}




