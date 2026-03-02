package application;

import entities.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Employee> list = new ArrayList<>();

        System.out.println("Enter the number of employees");
        int numberEmployees = sc.nextInt();

        for (int i = 0; i < numberEmployees; i++) {
            sc.nextLine();
            System.out.println("Employee #" + (i + 1) + ": ");
            System.out.print("Enter you ID: ");
            int id = sc.nextInt();
            while(hasId(list, id)){
                System.out.println("This id exists! Try again:");
                id = sc.nextInt();
            }
            sc.nextLine();

            System.out.print("Enter you Name: ");
            String name = sc.nextLine();
            System.out.print("Enter you salary: ");
            Double salary = sc.nextDouble();

            Employee empy = new Employee(name, id, salary);

            list.add(empy);
        }
        System.out.println(list);
        System.out.println("Enter the id of the employee who will receive the raise: ");
        int ID = sc.nextInt();
        Employee empFound = null;
        for (int i = 0; i < list.size(); i++) {
            if (ID == list.get(i).getId()) {
                System.out.println("This id exists:  " + ID);
                empFound = list.get(i);
                break;
            }
        }
        if (empFound != null) {
            System.out.println("What is the percent: ");
            Double salary = sc.nextDouble();
            empFound.increaseSalary(salary);
            System.out.println("Salary Update: " + empFound.getSalary());

        } else {
            System.out.println("This id does not exist!");
        }
        System.out.println(list);

        sc.close();
    }public static boolean hasId(List<Employee> list, int id){
        return list.stream().anyMatch(emp -> emp.getId() == id);
    }
}
