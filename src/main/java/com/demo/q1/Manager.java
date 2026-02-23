package com.demo.q1;

public class Manager extends Employee {
    private int bonus;

    public Manager(int id, String name, double salary,int bonus) {
        super(id, name, salary);
        this.bonus=bonus;
    }

    @Override
    public void display() {

        super.display();
        System.out.println(super.getId()+" "+super.getName()+" "+super.getSalary()+" "+bonus);
    }
}
