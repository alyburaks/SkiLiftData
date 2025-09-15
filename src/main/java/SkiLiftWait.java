import java.util.Scanner;

public class SkiLiftWait {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of people in line: ");
        int numOfPeople = scanner.nextInt();
        System.out.print("Lift capacity per chair: ");
        int capacity = scanner.nextInt();
        System.out.print("Ride time (minutes per cycle): ");
        int rideTime = scanner.nextInt();
        System.out.print("Your position in line: ");
        int linePos = scanner.nextInt();

        Line line = new Line(numOfPeople);
        Lift lift = new Lift(capacity, rideTime);

        Calculator[] calculators = {
                new BasicWaitTimeCalc(),
                new RandWaitTimeCalc()};
        String[] names = {"Basic Calculator", "Randomized Calculator"};

        for (int i = 0; i < calculators.length; i++) {
            Calculator calculator = calculators[i];
            System.out.println("\n--- " + names[i] + " ---");
            System.out.println("Total cycles needed: " + calculator.calculateTotalCycles(line, lift));
            System.out.println("Your estimated wait time: " + calculator.calculateWaitForPosition(linePos, lift) + " minutes");
            System.out.printf("Average wait time: %.2f minutes%n", calculator.calculateAverageWait(line, lift));
        }

        int runs = 100;
        double simAvgWait = SimulationRunner.runAverageWait(line, lift, new RandWaitTimeCalc(), runs);
        double simAvgUserWait = SimulationRunner.runAverageUserWait(line, lift, new RandWaitTimeCalc(), runs, linePos);

        System.out.println("\n--- Simulation (Randomized Calculator, " + runs + " runs) ---");
        System.out.printf("Average wait time across simulations: %.2f minutes%n", simAvgWait);
        System.out.printf("Your estimated wait time across simulations: %.2f minutes%n", simAvgUserWait);

        scanner.close();
    }
}
