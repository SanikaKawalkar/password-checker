import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a password to check: ");
        String password = scanner.nextLine();
        
        int score = 0;
        
        if (password.length() >= 8) score++;
        if (password.length() >= 12) score++;
        if (password.matches(".*[A-Z].*")) score++;
        if (password.matches(".*[a-z].*")) score++;
        if (password.matches(".*[0-9].*")) score++;
        if (password.matches(".*[!@#$%^&*()].*")) score++;
        
        System.out.println("\n--- Results ---");
        System.out.println("Length: " + password.length());
        System.out.println("Score: " + score + "/6");
        
        if (score <= 2) System.out.println("Strength: WEAK ❌");
        else if (score <= 4) System.out.println("Strength: MEDIUM ⚠️");
        else System.out.println("Strength: STRONG ✅");
    }
}