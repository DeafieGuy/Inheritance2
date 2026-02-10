import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class WorkerTest {

    @Test
    void testConstructorAndGetters() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        assertEquals("123", w.getID());
        assertEquals("John", w.getFirstName());
        assertEquals("Doe", w.getLastName());
        assertEquals("Mr.", w.getTitle());
        assertEquals(1990, w.getYOB());
        assertEquals(20.0, w.getHourlyPayRate());
    }

    @Test
    void testCalculateWeeklyPay_NoOvertime() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        double pay = w.calculateWeeklyPay(40);
        assertEquals(800.0, pay);
    }

    @Test
    void testCalculateWeeklyPay_WithOvertime() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        double pay = w.calculateWeeklyPay(50);
        // 40 * 20 = 800
        // 10 * 20 * 1.5 = 300
        assertEquals(1100.0, pay);
    }

    @Test
    void testCalculateWeeklyPay_ZeroHours() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        assertEquals(0.0, w.calculateWeeklyPay(0));
    }

    @Test
    void testCalculateWeeklyPay_NegativeHoursThrows() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        assertThrows(IllegalArgumentException.class, () -> w.calculateWeeklyPay(-5));
    }

    @Test
    void testDisplayWeeklyPay_Output() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        w.displayWeeklyPay(50);

        String output = out.toString();

        assertTrue(output.contains("Regular Hours"));
        assertTrue(output.contains("Overtime Hours"));
        assertTrue(output.contains("Total Pay"));
    }

    @Test
    void testSerialization_CSV() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        String csv = w.toCSV();
        assertTrue(csv.contains("123"));
        assertTrue(csv.contains("John"));
        assertTrue(csv.contains("20.0"));
    }

    @Test
    void testSerialization_JSON() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        String json = w.toJSON();
        assertTrue(json.contains("\"hourlyPayRate\":20.0"));
    }

    @Test
    void testSerialization_XML() {
        Worker w = new Worker("123", "John", "Doe", "Mr.", 1990, 20.0);

        String xml = w.toXML();
        assertTrue(xml.contains("<hourlyPayRate>20.0</hourlyPayRate>"));
    }
}
