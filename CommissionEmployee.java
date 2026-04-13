/*
* Name: Dan D
* Date: 4/11/2026
* Assignment: SDC330L Week 1 Project
*
* CommissionEmployee class
*/

import java.util.ArrayList;

public class CommissionEmployee extends Employee {
    //Class properties
    ArrayList<Commission> Commissions;

    //4-parameter constructor
    public CommissionEmployee(String name, String gender, String dob) {
        super(name, gender, dob);
        Commissions = new ArrayList<Commission>();
    }

    //methods
    //addCommission using pre-existing Commission object
    public void addCommission(Commission commission) {
        Commissions.add(commission);
    }

    //addCommission using name and rate
    public void addCommission(String name, int rate) {
        Commissions.add(new Commission(name, rate));
    }

    public int getCommissionCount() {
        return Commissions.size();
    }

    public int getTotalCommissionSales() {
        int total = 0;
        for (Commission commission : Commissions) {
            total += commission.getRate();
        }
        return total;
    }

    public String getCommissionEmployee() {
        return String.format("%s%s%d\n%s%d\n", 
            getEmployee(),
            "Number of Commissions: ", getCommissionCount(),
            "Total Commission Sales: ", getTotalCommissionSales()
        );
    }

    @Override
    public String toString() {
        return getCommissionEmployee();
    }
}
