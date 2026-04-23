package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class EmployeePayrollCalculator {
    public static void main(String[] args) {
        System.out.println("=== EMPLOYEE PAYROLL SYSTEM ===\n");

        ArrayList<Employee> employees = new ArrayList<Employee>();

        try {
            FileReader fileReader = new FileReader("employees.csv");

            BufferedReader bufReader = new BufferedReader(fileReader);

            String line = bufReader.readLine();
            System.out.println("Skipping header: " + line);

            while ((line = bufReader.readLine()) != null) {
                System.out.println("Reading: " + line);

                String[] parts = line.split("\\|");

                // Parse the data
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double hoursWorked = Double.parseDouble(parts[2]);
                double payRate = Double.parseDouble(parts[3]);

                // Create employee and add to list
                Employee emp = new Employee(id, name, hoursWorked, payRate);
                employees.add(emp);
            }

            bufReader.close();

            System.out.println("\nSuccessfully loaded " + employees.size() + " employees");

        } catch (IOException e) {
            System.out.println("ERROR: Could not read the file!");
            System.out.println("Make sure employees.csv exists in project root");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid number in file!");
            e.printStackTrace();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ERROR: File format is incorrect!");
            System.out.println("Expected format: id|name|hours|rate");
            e.printStackTrace();
        }

        System.out.println("\n=== PAYROLL REPORT ===");
        double totalPayroll = 0;

        for (Employee emp : employees) {
            double pay = emp.getGrossPay();
            totalPayroll += pay;
            System.out.printf("%-20s: $%,.2f\n", emp.getName(), pay);
        }

        System.out.println("------------------------");
        System.out.printf("Total Payroll: $%,.2f\n", totalPayroll);
    }
}