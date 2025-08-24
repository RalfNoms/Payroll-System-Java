/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package payrollsystem;

/**
 *
 * @author JOHN MICHAEL
 */
public class PayrollSystem {

    private int id;
    private String name;
    private String department;
    private int day;
    private int rate;
    private int tax;
    private int salary;
    
    public PayrollSystem(int id, String name, String department ,int day, int rate, int tax, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.day = day;
        this.rate = rate;
        this.tax = tax;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getname() {
        return name;
    }

    public String getdepartment() {
        return department;
    }

    public int getday() {
        return day;
    }
    
    public int getrate() {
        return rate;
    }
     public int gettax() {
        return tax;
    }
    
    public int getsalary() {
        return salary;
    }
    
    

    
}
