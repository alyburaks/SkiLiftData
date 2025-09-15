public interface Calculator {

    int calculateTotalCycles(Line line, Lift lift);
    int calculateWaitForPosition(int position, Lift lift);
    double calculateAverageWait(Line line, Lift lift);
}
