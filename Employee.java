/*
* Name: Dan D
* Date: 4/11/2026
* Assignment: SDC330L Week 1 Project
*
* Employee class
*/

public class Employee {
    //Class properties
    String Name;
    String Gender;
    String DOB;

    //3-parameter constructor
    public Employee(String name, String gender, String dob) {
        Name = name;
        Gender = gender;
        DOB = dob;
    }

    //getter and setters
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }
    
    public String getGender() {
        return Gender;
    }

    public void setGender(String gender) {
        Gender = gender;
    }

    public String getDOB() {
        return DOB;
    }

    public void setDOB(String dob) {
        DOB = dob;
    }

    //methods
    public String getEmployee() {
        return String.format("%s%s\n%s%s\n%s%s\n", 
            "Name: ", Name,
            "Gender: ", Gender,
            "Date of Birth: ", DOB
        );
    }

    @Override
    public String toString() {
        return getEmployee();
    }
}
