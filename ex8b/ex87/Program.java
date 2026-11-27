import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Exercise 8.7 - observable Program, PULL strategy, two observer interfaces.
 * Observers only ever see the Program through ReadOnlyProgram.
 */
public class Program implements ReadOnlyProgram {

    private final Map<DayOfWeek, Show> aShows = new EnumMap<>(DayOfWeek.class);
    private final List<AdditionObserver> aAdditionObservers = new ArrayList<>();
    private final List<RemovalObserver> aRemovalObservers = new ArrayList<>();
    private DayOfWeek aLastChangedDay; // state that observers pull; null after a clear

    public Program() {
        for (DayOfWeek day : DayOfWeek.values()) {
            aShows.put(day, NullShow.INSTANCE);
        }
    }

    /* ---------- Subject (observable) part: one registry per interface ---------- */

    public void addAdditionObserver(AdditionObserver pObserver) {
        if (!aAdditionObservers.contains(pObserver)) {
            aAdditionObservers.add(pObserver);
        }
    }

    public void removeAdditionObserver(AdditionObserver pObserver) {
        aAdditionObservers.remove(pObserver);
    }

    public void addRemovalObserver(RemovalObserver pObserver) {
        if (!aRemovalObservers.contains(pObserver)) {
            aRemovalObservers.add(pObserver);
        }
    }

    public void removeRemovalObserver(RemovalObserver pObserver) {
        aRemovalObservers.remove(pObserver);
    }

    /* ---------- Mutators: NOT visible through ReadOnlyProgram ---------- */

    /**
     * @pre pShow != null && !pShow.isNull() && pDay != null
     */
    public void add(Show pShow, DayOfWeek pDay) {
        assert pShow != null && !pShow.isNull() && pDay != null;
        aShows.put(pDay, pShow.copy());
        aLastChangedDay = pDay;
        for (AdditionObserver observer : new ArrayList<>(aAdditionObservers)) {
            observer.showAdded(this);               // pull: observer sees ReadOnlyProgram
        }
    }

    /**
     * Observers are only notified if there actually was a show to remove.
     *
     * @pre pDay != null
     */
    public void remove(DayOfWeek pDay) {
        assert pDay != null;
        Show removed = aShows.put(pDay, NullShow.INSTANCE);
        if (!removed.isNull()) {
            aLastChangedDay = pDay;
            for (RemovalObserver observer : new ArrayList<>(aRemovalObservers)) {
                observer.showRemoved(this);
            }
        }
    }

    public void clear() {
        for (DayOfWeek day : DayOfWeek.values()) {
            aShows.put(day, NullShow.INSTANCE);
        }
        aLastChangedDay = null;
        for (RemovalObserver observer : new ArrayList<>(aRemovalObservers)) {
            observer.programCleared(this);
        }
    }

    /* ---------- Queries: exposed through ReadOnlyProgram ---------- */

    @Override
    public Show get(DayOfWeek pDay) {
        assert pDay != null;
        return aShows.get(pDay).copy();
    }

    @Override
    public boolean isEmpty() {
        for (Show show : aShows.values()) {
            if (!show.isNull()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public Optional<DayOfWeek> getLastChangedDay() {
        return Optional.ofNullable(aLastChangedDay);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (DayOfWeek day : DayOfWeek.values()) {
            result.append(day).append(": ").append(aShows.get(day).description()).append("\n");
        }
        return result.toString();
    }
}
