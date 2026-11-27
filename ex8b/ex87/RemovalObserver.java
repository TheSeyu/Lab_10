/**
 * Exercise 8.7 - observer interface #2: interested in the events that
 * REMOVE shows from the program (removing one show, or clearing them all).
 * PULL strategy, like AdditionObserver.
 */
public interface RemovalObserver {

    void showRemoved(ReadOnlyProgram pProgram);

    void programCleared(ReadOnlyProgram pProgram);
}
