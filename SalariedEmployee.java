/*
* Name: Dan D
* Date: 4/11/2026
* Assignment: SDC330L Week 1 Project
*
* SalariedEmployee class
*/

public class SalariedEmployee extends Employee {
    //Class properties (Yearly salary)
    int Salary;

    //4-parameter constructor
    public SalariedEmployee(String name, String gender, String dob, int salary) {
        super(name, gender, dob);
        Salary = salary;
    }

    //getter and setter
    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }

    //methods
    public int getMonthlySalary() {
        return Salary / 12;
    }

    public String getSalariedEmployee() {
        return String.format("%s%s%d\n", 
            getEmployee(),
            "Yearly Salary: ", Salary
        );
    }

    @Override
    public String toString() {
        return getSalariedEmployee();
    }
}
