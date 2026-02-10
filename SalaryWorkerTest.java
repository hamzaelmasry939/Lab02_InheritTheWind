import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryWorkerTest {
    private SalaryWorker worker;
    @BeforeEach
    void setUp() {
        worker = new SalaryWorker("000001", "Bob", "Marley", "Mr.", 1980);
    }

    @Test
    void setAnnualSalary() {
        worker.setAnnualSalary(52000);

    }

    @Test
    void displayWeeklyPay() {
        worker.setAnnualSalary(52000);
    }

    @Test
    void toCSV() {
        worker.setAnnualSalary(52000);
        String csv = worker.toCSV();
        assertNotNull(csv);
        assertTrue(csv.contains("52000"));
    }

    @Test
    void toJSON() {
        worker.setAnnualSalary(52000);
        String json = worker.toJSON();
        assertNotNull(json);
        assertTrue(json.contains("52000"));
    }


}