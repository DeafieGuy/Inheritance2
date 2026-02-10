public class Person {

    // Fields
    private final String ID;       // Immutable once set
    private String firstName;
    private String lastName;
    private String title;          // Mr., Mrs., Ms., Dr., Prof., etc.
    private int YOB;               // Year of birth

    // Constructor
    public Person(String ID, String firstName, String lastName, String title, int YOB) {
        if (ID == null || ID.isBlank())
            throw new IllegalArgumentException("ID cannot be null or empty.");

        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name cannot be null or empty.");

        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("Last name cannot be null or empty.");

        if (title == null)
            title = ""; // Titles *can* be empty per your earlier requirements

        if (YOB < 1000 || YOB > 9999)
            throw new IllegalArgumentException("Year of birth must be a 4‑digit year.");

        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.YOB = YOB;
    }

    // Getters
    public String getID() {
        return ID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getTitle() {
        return title;
    }

    public int getYOB() {
        return YOB;
    }

    // Setters (ID intentionally omitted — immutable)
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name cannot be empty.");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("Last name cannot be empty.");
        this.lastName = lastName;
    }

    public void setTitle(String title) {
        if (title == null)
            title = "";
        this.title = title;
    }

    public void setYOB(int YOB) {
        if (YOB < 1000 || YOB > 9999)
            throw new IllegalArgumentException("Year of birth must be a 4‑digit year.");
        this.YOB = YOB;
    }

    // Utility Methods
    public String fullName() {
        return firstName + " " + lastName;
    }

    public String formalName() {
        return title + " " + fullName();
    }

    public int age(int currentYear) {
        return currentYear - YOB;
    }

    public int age() {
        int year = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        return age(year);
    }

    // ---------------------------------------------------------
    // Polymorphic hooks (default implementations)
    // Subclasses like Worker and SalaryWorker override these.
    // ---------------------------------------------------------
    public double calculateWeeklyPay(double hoursWorked) {
        // Default: generic person has no pay; subclasses should override.
        throw new UnsupportedOperationException("calculateWeeklyPay is not supported for Person");
    }

    public void displayWeeklyPay(double hoursWorked) {
        // Default: nothing to display for a generic person; subclasses should override.
        throw new UnsupportedOperationException("displayWeeklyPay is not supported for Person");
    }

    // CSV Serialization
    public String toCSVDataString() {
        return ID + ", " + firstName + ", " + lastName + ", " + title + ", " + YOB;
    }

    @Override
    public String toString() {
        return formalName() + " (" + ID + ")";
    }

    protected String toCSV() {
        return toCSVDataString();
    }

    // JSON serialization (default)
    public String toJSON() {
        return "{"
                + "\"ID\":\"" + ID + "\","
                + "\"firstName\":\"" + firstName + "\","
                + "\"lastName\":\"" + lastName + "\","
                + "\"title\":\"" + title + "\","
                + "\"YOB\":" + YOB
                + "}";
    }

    // XML serialization (default)
    public String toXML() {
        return "<Person>"
                + "<ID>" + ID + "</ID>"
                + "<firstName>" + firstName + "</firstName>"
                + "<lastName>" + lastName + "</lastName>"
                + "<title>" + title + "</title>"
                + "<YOB>" + YOB + "</YOB>"
                + "</Person>";
    }
}
