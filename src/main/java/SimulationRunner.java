public class SimulationRunner {

    public static double runAverageWait(Line line, Lift lift, Calculator calculator, int runs) {
        double total = 0;

        for (int i = 0; i < runs; i++) {
            total += calculator.calculateAverageWait(line, lift);
        }
        return total / runs;
    }

    public static double runAverageUserWait(Line line, Lift lift, Calculator calculator, int runs, int position) {
        double total = 0;

        for (int i = 0; i < runs; i++) {
            total += calculator.calculateWaitForPosition(position, lift);
        }
        return total / runs;
    }
}
