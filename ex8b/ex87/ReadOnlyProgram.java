import java.time.DayOfWeek;
import java.util.Optional;

/**
 * Exercise 8.7 - Interface Segregation Principle.
 *
 * The narrow, QUERY-ONLY view of a Program that observers are allowed to see.
 * add(), remove() and clear() are deliberately not part of it, so an observer
 * cannot reference any method that changes the state of the Program.
 */
public interface ReadOnlyProgram {

    /** @return a copy of the show scheduled on the given day (a NullShow if none) */
    Show get(DayOfWeek pDay);

    /** @return true if no show is scheduled on any day */
    boolean isEmpty();

    /**
     * @return the day touched by the last add or remove,
     *         or empty if the last change was a clear (or nothing changed yet)
     */
    Optional<DayOfWeek> getLastChangedDay();
}
