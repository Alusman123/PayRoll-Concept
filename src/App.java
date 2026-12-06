import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of hours worked for contractual employee:");
        double input = scanner.nextDouble();
        EmployeeType ET = new EmployeeType();



        ET.contractual(input);

        scanner.close();

    }
}
