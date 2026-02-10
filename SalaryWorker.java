public class SalaryWorker extends Worker {
    double salary;

    public SalaryWorker(String IDNum, String firstName, String lastName, String title, int YOB){
        super(IDNum, firstName, lastName, title, YOB);
    }

    public double WeeklyPay(double hrsWorked){
        return salary / 52;
    }

    public void setAnnualSalary(double salary){
        this.salary = salary;
    }

    public void displayWeeklyPay(double hrsWorked){
        double weeklyPay = WeeklyPay(hrsWorked);
        System.out.printf("%s: Annual Salary: $%.2f, Weekly Pay: $%.2f (1/52 of annual)%n", fullName(),
                salary, weeklyPay);

    }

    public String toCSV(){
        return super.toCSV() + ',' + salary;

    }

    public String toJSON(){
        return super.toJSON() + ",\"" + salary + "\"";
    }

    public String toXML(){
        return super.toXML() + "<salary>" + salary + "</salary>";
    }
}


