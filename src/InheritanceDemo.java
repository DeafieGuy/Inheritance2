import java.util.ArrayList;

public class InheritanceDemo {

    public static void main(String[] args) {

        // ---------------------------------------------------------
        // 1. Create Workers and SalaryWorkers
        // ---------------------------------------------------------
        ArrayList<Worker> workers = new ArrayList<>();

        // 3 Hourly Workers
        workers.add(new Worker("W001", "John", "Doe", "Mr.", 1990, 20.00));
        workers.add(new Worker("W002", "Sarah", "Mills", "Ms.", 1988, 22.50));
        workers.add(new Worker("W003", "Carlos", "Reyes", "Mr.", 1995, 18.75));

        // 3 Salary Workers
        workers.add(new SalaryWorker("S001", "Alice", "Smith", "Dr.", 1985, 0.0, 52000.00));
        workers.add(new SalaryWorker("S002", "Brian", "Taylor", "Mr.", 1979, 0.0, 78000.00));
        workers.add(new SalaryWorker("S003", "Emily", "Clark", "Prof.", 1992, 0.0, 65000.00));

        // ---------------------------------------------------------
        // 2. Weekly Hours for 3 Weeks
        // ---------------------------------------------------------
        double[] weeklyHours = {40, 50, 40};

        // ---------------------------------------------------------
        // Display Header
        // ---------------------------------------------------------
        System.out.println("==============================================================");
        System.out.println("                 WEEKLY PAYROLL REPORT");
        System.out.println("==============================================================");

        // ---------------------------------------------------------
        // Loop through each week
        // ---------------------------------------------------------
        for (int week = 0; week < weeklyHours.length; week++) {
            double hours = weeklyHours[week];

            System.out.println("\n---------------------- WEEK " + (week + 1) + " ----------------------");
            System.out.printf("Hours Worked: %.2f%n%n", hours);

            // Loop through each worker
            for (Worker w : workers) {
                w.displayWeeklyPay(hours);
            }
        }

        System.out.println("==============================================================");
        System.out.println("                     END OF REPORT");
        System.out.println("==============================================================");
    }
}
