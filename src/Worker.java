public class Worker extends Person {

    // Fields
    private double hourlyPayRate;

    // Constructor
    public Worker(String ID, String firstName, String lastName, String title, int YOB,
                  double hourlyPayRate) {
        super(ID, firstName, lastName, title, YOB);

        if (hourlyPayRate < 0)
            throw new IllegalArgumentException("Hourly pay rate cannot be negative.");

        this.hourlyPayRate = hourlyPayRate;
    }

    // Getter / Setter
    public double getHourlyPayRate() {
        return hourlyPayRate;
    }

    public void setHourlyPayRate(double hourlyPayRate) {
        if (hourlyPayRate < 0)
            throw new IllegalArgumentException("Hourly pay rate cannot be negative.");
        this.hourlyPayRate = hourlyPayRate;
    }

    // Weekly Pay Calculation
    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked < 0)
            throw new IllegalArgumentException("Hours worked cannot be negative.");

        double regularHours = Math.min(40, hoursWorked);
        double overtimeHours = Math.max(0, hoursWorked - 40);

        double regularPay = regularHours * hourlyPayRate;
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;

        return regularPay + overtimePay;
    }

    // Display Weekly Pay Breakdown
    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double regularHours = Math.min(40, hoursWorked);
        double overtimeHours = Math.max(0, hoursWorked - 40);

        double regularPay = regularHours * hourlyPayRate;
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;
        double totalPay = regularPay + overtimePay;

        System.out.println("Weekly Pay for " + getFirstName() + " " + getLastName());
        System.out.println("--------------------------------------------");
        System.out.printf("Regular Hours: %.2f | Regular Pay: $%.2f%n", regularHours, regularPay);
        System.out.printf("Overtime Hours: %.2f | Overtime Pay: $%.2f%n", overtimeHours, overtimePay);
        System.out.printf("Total Pay: $%.2f%n", totalPay);
        System.out.println();
    }

    // Serialization Overrides
    @Override
    public String toCSV() {
        return super.toCSV() + ", " + hourlyPayRate;
    }

    @Override
    public String toJSON() {
        return "{"
                + "\"ID\":\"" + getID() + "\","
                + "\"firstName\":\"" + getFirstName() + "\","
                + "\"lastName\":\"" + getLastName() + "\","
                + "\"title\":\"" + getTitle() + "\","
                + "\"YOB\":" + getYOB() + ","
                + "\"hourlyPayRate\":" + hourlyPayRate
                + "}";
    }

    @Override
    public String toXML() {
        return "<Worker>"
                + "<ID>" + getID() + "</ID>"
                + "<firstName>" + getFirstName() + "</firstName>"
                + "<lastName>" + getLastName() + "</lastName>"
                + "<title>" + getTitle() + "</title>"
                + "<YOB>" + getYOB() + "</YOB>"
                + "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate>"
                + "</Worker>";
    }
}
