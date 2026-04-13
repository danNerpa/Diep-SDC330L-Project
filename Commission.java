/*
* Name: Dan D
* Date: 4/11/2026
* Assignment: SDC330L Week 1 Project
*
* Commission class
*/

public class Commission {
    //Class properties
    String Name;
    int Rate;

    //2-parameter constructor
    public Commission(String name, int rate) {
        Name = name;
        Rate = rate;
    }

    //getter and setter
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getRate() {
        return Rate;
    }

    public void setRate(int rate) {
        Rate = rate;
    }

    //methods
    public String getCommission() {
        return String.format("%s%s\n%s%d\n", 
            "Name: ", Name,
            "Rate: ", Rate
        );
    }

    @Override
    public String toString() {
        return getCommission();
    }
}
