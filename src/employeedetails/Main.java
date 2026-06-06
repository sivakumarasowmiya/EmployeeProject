package employeedetails;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Employee ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Employee Name : ");
        String name = sc.nextLine();

        double[] salary = new double[3];

        System.out.println("Enter 3 Monthly Salaries:");
        for (int i = 0; i < 3; i++) {
            salary[i] = sc.nextDouble();
        }

        Employee emp = new Employee(id, name, salary);

        emp.displayDetails();

        sc.close();
    }
}