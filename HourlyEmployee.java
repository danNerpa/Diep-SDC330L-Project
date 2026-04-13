/*
* Name: Dan D
* Date: 4/11/2026
* Assignment: SDC330L Week 1 Project
*
* HourlyEmployee class
*/

public class HourlyEmployee extends Employee {
    //Class properties
    int Hours; //Weekly
    int HourlyRate;

    //4-parameter constructor
    public HourlyEmployee(String name, String gender, String dob, int hours, int hourlyRate) {
        super(name, gender, dob);
        HourlyRate = hourlyRate;
        Hours = hours;
    }

    //getter and setter
    public int getHours() {
        return Hours;
    }

    public void setHours(int hours) {
        Hours = hours;
    }

    public int getHourlyRate() {
        return HourlyRate;
    }

    public void setHourlyRate(int hourlyRate) {
        HourlyRate = hourlyRate;
    }

    //methods
    public int getWeeklyPay() {
        return Hours * HourlyRate;
    }

    public int getYearlyPay() {
        return getWeeklyPay() * 52;
    }

    public String getHourlyEmployee() {
        return String.format("%s%s%d\n%s%d\n%s%d\n", 
            getEmployee(),
            "Hours Worked Weekly: ", Hours,
            "Hourly Rate: ", HourlyRate,
            "Yearly Pay: ", getYearlyPay()
        );
    }

    @Override
    public String toString() {
        return getHourlyEmployee();
    }
}
