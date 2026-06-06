package employeedetails;

public class Employee {
    int empId;
    String empName;
    double[] monthlySalary;

    Employee(int empId, String empName, double[] monthlySalary) {
        this.empId = empId;
        this.empName = empName;
        this.monthlySalary = monthlySalary;
    }

    double calculateTotalSalary() {
        double total = 0;

        for (double salary : monthlySalary) {
            total += salary;
        }

        return total;
    }

    double calculateAverageSalary() {
        return calculateTotalSalary() / monthlySalary.length;
    }

    int countVowels() {
        int count = 0;
        String name = empName.toLowerCase();

        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }

    String reverseName() {
        String reverse = "";

        for (int i = empName.length() - 1; i >= 0; i--) {
            reverse += empName.charAt(i);
        }

        return reverse;
    }

    void displayDetails() {
        System.out.println("\nEmployee ID : " + empId);
        System.out.println("Employee Name : " + empName);

        System.out.println("\nTotal Salary : " + calculateTotalSalary());
        System.out.println("Average Salary : " + calculateAverageSalary());

        System.out.println("\nNumber of Vowels : " + countVowels());

        System.out.println("\nReversed Name : " + reverseName());
    }
}