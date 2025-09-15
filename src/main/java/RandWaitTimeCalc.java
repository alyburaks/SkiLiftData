import java.util.Random;

public class RandWaitTimeCalc implements Calculator {
    private Random rand = new Random();

    public RandWaitTimeCalc() {
        this.rand = new Random();
    }

    @Override
    public int calculateTotalCycles(Line line, Lift lift) {
        int peopleLeft = line.getPeople();
        int cycles = 0;

        while (peopleLeft > 0) {
            int min = lift.getCapacity() / 2;
            int max = lift.getCapacity();
            int load = rand.nextInt(max - min + 1) + min;
            peopleLeft -= load;
            cycles++;
        }
        return cycles;
    }

    @Override
    public int calculateWaitForPosition(int position, Lift lift) {
        int currentPosition = 0;
        int cycles = 0;

        while (currentPosition < position) {
            int min = lift.getCapacity() / 2;
            int max = lift.getCapacity();
            int load = rand.nextInt(max - min + 1) + min;
            currentPosition += load;
            cycles++;
        }
        return (cycles - 1) * lift.getRideTime();
    }

    @Override
    public double calculateAverageWait(Line line, Lift lift) {
        int totalWait = 0;

        for (int person = 1; person <= line.getPeople(); person++) {
            totalWait += calculateWaitForPosition(person, lift);
        }
        return (double) totalWait / line.getPeople();
    }
}
