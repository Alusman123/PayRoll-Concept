public class EmployeeType extends App {

  Double permonth = 7000.0;
   static Double perhour = 50.50;
   Double Basepay = 500.0;

  // Regular base pay is per month 7000 pesos
  public static void regular() {
    System.out.println("Regular employee base pay is 700 pesos per month.");
  }

  // Contractual base pay is per hour 50 pesos
  public static void contractual(Double hoursWorked) {
    Double basePay = perhour * hoursWorked;
    System.out.println("Contractual employee base pay is " + basePay + " pesos for " + hoursWorked + " hours worked.");
    
  }

  // Commission base pay is per day 500 pesos
  public static void commission(int BasicSalary) {
    System.out.println("Commission employee base pay is 500 pesos per day.");
  }


}
