/**
 * Concrete observer (pull) that only cares about additions, so it implements
 * only AdditionObserver and never receives removal or clear events.
 */
public class AdditionCounter implements AdditionObserver {

    private int aCount = 0;

    @Override
    public void showAdded(ReadOnlyProgram pProgram) {
        aCount++;
        System.out.println("AdditionCounter : " + aCount + " addition(s) so far");
    }
}
