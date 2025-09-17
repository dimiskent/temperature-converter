import java.util.Scanner;
public class UserInput {
    Scanner scanner;
    public UserInput() {
        scanner = new Scanner(System.in);
    }
    public double getDouble() {
        while(true) {
            System.out.print("Enter number of degrees: ");
            if(scanner.hasNextDouble()) {
                return scanner.nextDouble();
            } else {
                System.out.println("Please input a valid number!");
                scanner.next();
            }
        }
    }
    public char getTempType() {
        char verifier;
        do {
            System.out.print("Enter original temp type (C/F): ");
            verifier = scanner.next().toUpperCase().charAt(0);
        } while (verifier != 'F' && verifier != 'C');
        return verifier;
    }
    public boolean exitPrompt() {
        System.out.print("Exit? (y/N): ");
        return scanner.next().toLowerCase().charAt(0) == 'y';
    }
    public void closeInput() {
        scanner.close();
    }
}
