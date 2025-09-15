import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RandWaitTimeCalcTest {

    @Test
    public void testCalculateTotalCyclesWithinRange() {
        Line line = new Line(20);
        Lift lift = new Lift(6, 10);
        RandWaitTimeCalc calc = new RandWaitTimeCalc();

        int cycles = calc.calculateTotalCycles(line, lift);

        assertTrue(cycles >= 4 && cycles <= 7, "Cycles should be within expected range");
    }

    @Test
    public void testCalculateWaitForPositionWithinRange() {
        Lift lift = new Lift(6, 10);
        RandWaitTimeCalc calc = new RandWaitTimeCalc();

        int wait = calc.calculateWaitForPosition(10, lift);

        assertTrue(wait >= 0 && wait <= 20, "Wait should be within expected range");
    }

    @Test
    public void testAverageWaitConsistent() {
        Line line = new Line(12);
        Lift lift = new Lift(4, 10);
        RandWaitTimeCalc calc = new RandWaitTimeCalc();

        double avgWait = calc.calculateAverageWait(line, lift);

        int maxWait = (int)Math.ceil((double)line.getPeople() / (lift.getCapacity() / 2) - 1) * lift.getRideTime();
        assertTrue(avgWait >= 0 && avgWait <= maxWait, "Average wait should be reasonable");
    }

    @Test
    public void testSimulationUserWaitConsistency() {
        Lift lift = new Lift(5, 10);
        RandWaitTimeCalc calc = new RandWaitTimeCalc();
        int runs = 100;
        int position = 7;

        double totalWait = 0;
        for (int i = 0; i < runs; i++) {
            totalWait += calc.calculateWaitForPosition(position, lift);
        }
        double avgWait = totalWait / runs;

        int minWait = 0;
        int maxWait = (int)Math.ceil((double)position / (lift.getCapacity() / 2) - 1) * lift.getRideTime();
        assertTrue(avgWait >= minWait && avgWait <= maxWait,
                "Simulation average wait for user should be within expected range");
    }

}