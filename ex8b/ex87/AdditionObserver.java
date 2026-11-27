/**
 * Exercise 8.7 - observer interface #1: interested only in ADDITION events.
 * PULL strategy: the notification carries no data, the observer queries the
 * read-only view of the program.
 */
public interface AdditionObserver {

    void showAdded(ReadOnlyProgram pProgram);
}
