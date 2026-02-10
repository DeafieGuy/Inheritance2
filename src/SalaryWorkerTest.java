import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class SalaryWorkerTest {

    @Test
    void testConstructorAndGetters() {
        SalaryWorker sw = new SalaryWorker(
                "999", "Alice", "Smith", "Dr.", 1985,
                0.0, 52000.0
        );

        assertEquals("999", sw.getID());
        assertEquals("Alice", sw.getFirstName());
        assertEquals("Smith", sw.getLastName());
        assertEquals("Dr.", sw.getTitle());
        assertEquals(1985, sw.getYOB());
        assertEquals(52000.0, sw.getAnnualSalary());
    }

    @Test
    void testCalculateWeeklyPay_IgnoresHours() {
        SalaryWorker sw = new SalaryWorker(
                "999", "Alice", "Smith", "Dr.", 1985,
                0.0, 52000.0
        );

        double expected = 52000.0 / 52.0;

        assertEquals(expected, sw.calculateWeeklyPay(10));
        assertEquals(expected, sw.calculateWeeklyPay(40));
        assertEquals(expected, sw.calculateWeeklyPay(100));
    }

    @Test
    void testDisplayWeeklyPay_Output() {
        SalaryWorker sw = new SalaryWorker(
                "999", "Alice", "Smith", "Dr.", 1985,
                0.0, 52000.0
        );

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        sw.displayWeeklyPay(40);

        String output = out.toString();

        assertTrue(output.contains("salaried"));
        assertTrue(output.contains("Annual Salary"));
        assertTrue(output.contains("Weekly Pay"));
    }

    @Test
    void testSerialization_CSV() {
        SalaryWorker sw = new SalaryWorker(
                "999", "Alice", "Smith", "Dr.", 1985,
                0.0, 52000.0
        );

        String csv = sw.toCSV();
        assertTrue(csv.contains("52000.0"));
    }

    @Test
    void testSerialization_JSON() {
        SalaryWorker sw = new SalaryWorker(
                "999", "Alice", "Smith", "Dr.", 1985,
                0.0, 52000.0
        );

        String json = sw.toJSON();
        assertTrue(json.contains("\"annualSalary\":52000.0"));
    }

    @Test
    void testSerialization_XML() {
        SalaryWorker sw = new SalaryWorker(
                "999", "Alice", "Smith", "Dr.", 1985,
                0.0, 52000.0
        );

        String xml = sw.toXML();
        assertTrue(xml.contains("<annualSalary>52000.0</annualSalary>"));
    }
}
