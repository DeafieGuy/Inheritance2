public class SalaryWorker extends Worker {

    // ---------------------------------------------------------
    // Fields
    // ---------------------------------------------------------
    private double annualSalary;

    // ---------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------
    public SalaryWorker(String ID, String firstName, String lastName, String title, int YOB,
                        double hourlyPayRate, double annualSalary) {

        // Call Worker constructor (which calls Person constructor)
        super(ID, firstName, lastName, title, YOB, hourlyPayRate);

        if (annualSalary < 0)
            throw new IllegalArgumentException("Annual salary cannot be negative.");

        this.annualSalary = annualSalary;
    }

    // ---------------------------------------------------------
    // Getter / Setter
    // ---------------------------------------------------------
    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        if (annualSalary < 0)
            throw new IllegalArgumentException("Annual salary cannot be negative.");
        this.annualSalary = annualSalary;
    }

    // ---------------------------------------------------------
    // Weekly Pay Calculation (Override)
    // ---------------------------------------------------------
    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        // hoursWorked intentionally ignored for polymorphism
        return annualSalary / 52.0;
    }

    // ---------------------------------------------------------
    // Display Weekly Pay (Override)
    // ---------------------------------------------------------
    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double weeklyPay = calculateWeeklyPay(hoursWorked);

        System.out.println("Weekly Pay for " + getFirstName() + " " + getLastName());
        System.out.println("--------------------------------------------");
        System.out.printf("This worker is salaried. Weekly pay is a fixed fraction of the annual salary.%n");
        System.out.printf("Annual Salary: $%.2f%n", annualSalary);
        System.out.printf("Weekly Pay (Annual / 52): $%.2f%n", weeklyPay);
        System.out.println();
    }

    // ---------------------------------------------------------
    // Serialization Overrides
    // ---------------------------------------------------------
    @Override
    public String toCSV() {
        return super.toCSV() + ", " + annualSalary;
    }

    @Override
    public String toJSON() {
        return "{"
                + "\"ID\":\"" + getID() + "\","
                + "\"firstName\":\"" + getFirstName() + "\","
                + "\"lastName\":\"" + getLastName() + "\","
                + "\"title\":\"" + getTitle() + "\","
                + "\"YOB\":" + getYOB() + ","
                + "\"hourlyPayRate\":" + getHourlyPayRate() + ","
                + "\"annualSalary\":" + annualSalary
                + "}";
    }

    @Override
    public String toXML() {
        return "<SalaryWorker>"
                + "<ID>" + getID() + "</ID>"
                + "<firstName>" + getFirstName() + "</firstName>"
                + "<lastName>" + getLastName() + "</lastName>"
                + "<title>" + getTitle() + "</title>"
                + "<YOB>" + getYOB() + "</YOB>"
                + "<hourlyPayRate>" + getHourlyPayRate() + "</hourlyPayRate>"
                + "<annualSalary>" + annualSalary + "</annualSalary>"
                + "</SalaryWorker>";
    }
}
