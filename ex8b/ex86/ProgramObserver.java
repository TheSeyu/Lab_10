import java.time.DayOfWeek;

/**
 * Exercise 8.6 - the SINGLE observer interface for a Program (PUSH strategy).
 * Every notification carries all the data about the event.
 */
public interface ProgramObserver {

    /** A show was added to the program on the given day. */
    void showAdded(Show pShow, DayOfWeek pDay);

    /** A show was removed from the given day (pShow is the show that was removed). */
    void showRemoved(Show pShow, DayOfWeek pDay);

    /** All the shows of the program were cleared. */
    void programCleared();
}
