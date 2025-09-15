public class BasicWaitTimeCalc implements Calculator {

    @Override
    public int calculateTotalCycles(Line line, Lift lift) {
        return (int) Math.ceil((double) line.getPeople() / lift.getCapacity());
    }

    @Override
    public int calculateWaitForPosition(int position, Lift lift) {
        int cycle = (int) Math.ceil((double) position / lift.getCapacity());
        return (cycle - 1) * lift.getRideTime();
    }

    @Override
    public double calculateAverageWait(Line line, Lift lift) {
        int totalWait = 0;
        for (int i = 1; i <= line.getPeople(); i++) {
            int cycle = (int) Math.ceil((double) i / lift.getCapacity());
            totalWait += (cycle - 1) * lift.getRideTime();
        }
        return (double) totalWait / line.getPeople();
    }
}
