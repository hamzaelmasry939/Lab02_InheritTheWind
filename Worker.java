public class Worker extends Person{
    private double hourlyPay;

    public Worker(String IDNum, String firstName, String lastname, String title, int YOB) {
        super(IDNum, firstName, lastname, title, YOB);
    }
    public void setHourlyPay(double rate){
        this.hourlyPay = rate;
    }

    public double WeeklyPay(double hrsWorked){
        if (hrsWorked <= 40) {
            return hourlyPay * hrsWorked;
        }
        else{
            double regPay = hourlyPay * 40;
            double overtimePay = hourlyPay * 1.5 * (hrsWorked - 40);
            return regPay + overtimePay;
        }
    }

    public void displayWeeklyPay(double hrsWorked){
        double pay = WeeklyPay(hrsWorked);
        if(hrsWorked <= 40) {
            System.out.println(fullName() + "earning $" + pay + " per week");

        }
        else{
            double regPay = hourlyPay * 40;
            double overtimeHRS = hrsWorked - 40;
            double overtimePay = hourlyPay * 1.5 * overtimeHRS;
            double totalPay = regPay + overtimePay;
            System.out.printf("%s:%n", fullName());
            System.out.printf("  Regular Hours: 40 at $%.2f = $%.2f%n", hourlyPay, regPay);
            System.out.printf("  Overtime Hours: %.0f at $%.2f = $%.2f%n", overtimeHRS, (hourlyPay * 1.5), overtimePay);
            System.out.printf("  Total Pay: $%.2f%n", totalPay);
        }
    }

    public String toCSV(){
        return super.toCSV() + ',' + hourlyPay;

    }
    public String toJSON(){
        return super.toJSON() + ",\"" + hourlyPay + "\"";
    }

    public String toXML(){
        return super.toXML() + "<hourlyPay>" + hourlyPay + "</hourlyPay>";
    }
}
