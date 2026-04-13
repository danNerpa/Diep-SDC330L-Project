/*
* Name: Dan D
* Date: 4/12/2026
* Assignment: SDC330L Week 1 Project
*
* Main class 
*/

public class App {
    public static void main(String[] args) throws Exception {
        //Header line
        System.out.println("Dan D - SDC330L Week 1 Project");
        System.out.println();

        //Create three objects of each class and print them to the console
        SalariedEmployee sE1 = new SalariedEmployee("Dan Diep", "NB", "10/15/2006", 55000);
        CommissionEmployee cE1 = new CommissionEmployee("Xavier Whitehead", "M", "9/6/2007");
        HourlyEmployee hE1 = new HourlyEmployee("Samantha Smith", "F", "3/22/2005", 40, 35);

        //Create three objects from the Commission class and add them to cE1.
        Commission c1 = new Commission("Property Sale", 15000);
        Commission c2 = new Commission("Car Sale", 12000);
        Commission c3 = new Commission("Boat Sale", 11000);

        cE1.addCommission(c1);
        cE1.addCommission(c2);
        cE1.addCommission(c3);

        //Print the objects to the console
        System.out.println(sE1);
        System.out.println(cE1);
        System.out.println(hE1);
    }
}
