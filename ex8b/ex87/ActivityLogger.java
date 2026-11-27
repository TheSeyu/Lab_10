import java.time.DayOfWeek;

/**
 * Concrete observer (pull) that implements BOTH interfaces: it logs additions,
 * removals and clears. Everything it prints is pulled from ReadOnlyProgram.
 */
public class ActivityLogger implements AdditionObserver, RemovalObserver {

    @Override
    public void showAdded(ReadOnlyProgram pProgram) {
        DayOfWeek day = pProgram.getLastChangedDay().get();
        System.out.println("ActivityLogger : added   on " + day + " -> " + pProgram.get(day).description());
    }

    @Override
    public void showRemoved(ReadOnlyProgram pProgram) {
        DayOfWeek day = pProgram.getLastChangedDay().get();
        System.out.println("ActivityLogger : removed on " + day + " -> now " + pProgram.get(day).description());
    }

    @Override
    public void programCleared(ReadOnlyProgram pProgram) {
        System.out.println("ActivityLogger : program cleared, empty = " + pProgram.isEmpty());
    }
}
