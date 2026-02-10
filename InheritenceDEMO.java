import java.util.ArrayList;

public class InheritenceDEMO {
    public static void main(String[] args) {
        Worker Bob = new Worker("1111", "Bob", "Marley", "Mr.", 1980);
        Worker Hamza = new Worker("1112", "Hamza", "Elmasry", "Mr.", 2007);
        Worker John = new Worker("1113", "John", "Pork", "Mr.", 1970);

        SalaryWorker Big = new SalaryWorker("2000", "Big", "Joe", "Mr.", 1990);
        SalaryWorker Peter = new SalaryWorker("2001", "Peter", "Parker", "Mr.", 1989);
        SalaryWorker Kill = new SalaryWorker("2002", "Kill", "Bill", "Ms.", 1998);




        ArrayList<Worker> Workers = new ArrayList<Worker>();
        Workers.add(Bob);
        Workers.add(Hamza);
        Workers.add(John);
        Workers.add(Big);
        Workers.add(Peter);
        Workers.add(Kill);

        int[] WeeklyHours = {40, 50, 40};

        Bob.setHourlyPay(20.00);
        Hamza.setHourlyPay(30.00);
        John.setHourlyPay(34.00);
        Big.setAnnualSalary(100000.00);
        Peter.setAnnualSalary(150000.00);
        Kill.setAnnualSalary(200000.00);

        System.out.printf("%-12s %-12s %-12s %-12s%n","Name", "week1", "week2", "week3");
        System.out.println("=========================================================");

        for(Worker Worker : Workers){
            double week1 = Worker.WeeklyPay(WeeklyHours[0]);
            double week2 = Worker.WeeklyPay(WeeklyHours[1]);
            double week3 = Worker.WeeklyPay(WeeklyHours[2]);
            System.out.printf("%-12s %-12.2f %-12.2f %-12.2f%n",Worker.getFirstName(),week1,week2,week3);
        }

        System.out.println("\n\nWeek2 Detailed Pay Breakdown (50 hours):");
        System.out.println("=========================================================");
        for(Worker worker : Workers){
            worker.displayWeeklyPay(WeeklyHours[1]);
        }
    }
}
