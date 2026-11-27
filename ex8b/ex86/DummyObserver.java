import java.time.DayOfWeek;

/**
 * Dummy concrete observer used to test the application of the pattern:
 * it only prints what it is told.
 */
public class DummyObserver implements ProgramObserver {

    @Override
    public void showAdded(Show pShow, DayOfWeek pDay) {
        System.out.println("DummyObserver : added   on " + pDay + " -> " + pShow.description());
    }

    @Override
    public void showRemoved(Show pShow, DayOfWeek pDay) {
        System.out.println("DummyObserver : removed on " + pDay + " -> " + pShow.description());
    }

    @Override
    public void programCleared() {
        System.out.println("DummyObserver : program cleared");
    }
}
