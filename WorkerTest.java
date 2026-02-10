import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WorkerTest {

    private Worker worker;
    @BeforeEach
    void setUp() {
        worker = new Worker("123", "Bob", "Marley", "Singer", 1980);
    }

    @Test
    void setIDNum() {
        worker.setIDNum("222");
        assertEquals("222", worker.getIDNum());
    }

    @Test
    void setFirstName() {
        worker.setFirstName("John");
        assertEquals("John", worker.getFirstName());
    }

    @Test
    void setLastname() {
        worker.setLastname("Pork");
        assertEquals("Pork", worker.getLastname());
    }

    @Test
    void setTitle() {
        worker.setTitle("Manager");
        assertEquals("Manager", worker.getTitle());
    }

    @Test
    void setYOB() {
        worker.setYOB(1970);
        assertEquals(1970, worker.getYOB());
    }

    @Test
    void testToString() {
        String result = worker.toString();
        assertNotNull(result);
        assertTrue(result.contains("Bob"));
        assertTrue(result.contains("Marley"));
    }

    @Test
    void toCSV() {
        String csv = worker.toCSV();
        assertNotNull(csv);
        assertTrue(csv.contains(","));
    }

    @Test
    void toJSON() {
        String json = worker.toJSON();
        assertNotNull(json);
        assertTrue(json.contains("{"));
        assertTrue(json.contains("}"));
    }

    @Test
    void toXML() {
        String xml = worker.toXML();
        assertNotNull(xml);
        assertTrue(xml.contains("<"));
        assertTrue(xml.contains(">"));
    }
    @Test
    void setHourlyPay() {
        worker.setHourlyPay(25.50);
    }
}