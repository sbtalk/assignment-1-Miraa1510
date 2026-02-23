package com.demo.q1;

public class EmployeeMain {
    static void main(String[] args) {
        Manager m=new Manager(101,"seshu",67000,1000);
        m.display();
        System.out.println("----------------");
        Employee e=new Employee(102,"jagadeesh",78000);
        e.display();
    }
}
