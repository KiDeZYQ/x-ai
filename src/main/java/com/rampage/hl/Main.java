package com.rampage.hl;

import java.util.*;

public class Main {

    private static final List<TaxInfo> TAX_INFOS = new ArrayList<>(7);

    static {
        TAX_INFOS.add(new TaxInfo(0,1500,0.03,0));
        TAX_INFOS.add(new TaxInfo(1500,4500,0.1,105));
        TAX_INFOS.add(new TaxInfo(4500,9000,0.2,555));
        TAX_INFOS.add(new TaxInfo(9000,35000,0.25,1005));
        TAX_INFOS.add(new TaxInfo(35000,55000,0.3,2755));
        TAX_INFOS.add(new TaxInfo(55000,80000,0.35,5505));
        TAX_INFOS.add(new TaxInfo(80000,Integer.MAX_VALUE,0.45,13505));
    }


    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();

        //write your code here......
        // 初始化三个雇员
        employees.add(new Employee("小明", 2500));
        employees.add(new Employee("小军", 8000));
        employees.add(new Employee("小红", 100000));
        calculateTax(employees);
    }

    private static void calculateTax(List<Employee> employees) {
        for (Employee employee : employees) {
            calculateOneTax(employee);
        }
    }

    private static void calculateOneTax(Employee employee) {
        double tax = 0;
        double salary = employee.getSalary() - 3500;
        for (TaxInfo taxInfo : TAX_INFOS) {
            // 超过计税范围直接跳出循环，TAX_INFOS已经是按从低到高排列
            if (salary < taxInfo.startSalary) {
                break;
            }
            tax += Math.max((Math.min(salary, taxInfo.endSalary) - taxInfo.startSalary) * taxInfo.taxRate - taxInfo.minusSalary, 0);
        }

        System.out.printf("%s应缴纳的个人所得税是：%.1f%n", employee.getName(), tax);
    }

    static class TaxInfo {
        private double startSalary;

        private double endSalary;

        private double taxRate;

        private double minusSalary;

        public TaxInfo(double startSalary, double endSalary, double taxRate, double minusSalary) {
            this.startSalary = startSalary;
            this.endSalary = endSalary;
            this.taxRate = taxRate;
            this.minusSalary = minusSalary;
        }
    }
}


class Employee{
    private String name;
    private double salary;
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}
