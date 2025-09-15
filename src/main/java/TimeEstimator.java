public class TimeEstimator {

    public static int calculateTotalCycles(Line line, Lift lift) {
        return (int) Math.ceil((double) line.getPeople() / lift.getCapacity());
    }

    public static int calculateWaitForPosition(int position, Lift lift) {
        int cycle = (int) Math.ceil((double) position / lift.getCapacity());
        return (cycle - 1) * lift.getRideTime();
    }

    public static double calculateAverageWait(Line line, Lift lift) {
        int totalWait = 0;
        for (int i = 1; i <= line.getPeople(); i++) {
            int cycle = (int) Math.ceil((double) i / lift.getCapacity());
            totalWait += (cycle - 1) * lift.getRideTime();
        }
        return (double) totalWait / line.getPeople();
    }
}
