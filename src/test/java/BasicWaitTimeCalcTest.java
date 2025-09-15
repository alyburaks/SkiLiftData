import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BasicWaitTimeCalcTest {

    @Test
    public void testCalculateTotalCycles() {
        Line line = new Line(25);
        Lift lift = new Lift(5, 10);
        BasicWaitTimeCalc calc = new BasicWaitTimeCalc();
        assertEquals(5, calc.calculateTotalCycles(line, lift));
    }

    @Test
    public void testCalculateWaitForPosition() {
        Lift lift = new Lift(5, 10);
        BasicWaitTimeCalc calc = new BasicWaitTimeCalc();
        assertEquals(20, calc.calculateWaitForPosition(11, lift));
    }

    @Test
    public void testCalculateAverageWait() {
        Line line = new Line(10);
        Lift lift = new Lift(5, 10);
        BasicWaitTimeCalc calc = new BasicWaitTimeCalc();
        assertEquals(5.0, calc.calculateAverageWait(line, lift));
    }

}