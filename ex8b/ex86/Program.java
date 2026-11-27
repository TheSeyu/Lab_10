import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Exercise 8.6 - the Program of Exercise 6.13 made observable
 * (push data-flow, one observer interface).
 *
 * A Program holds exactly one Show per day of the week; NullShow means "nothing".
 */
public class Program {

    private final Map<DayOfWeek, Show> aShows = new EnumMap<>(DayOfWeek.class);
    private final List<ProgramObserver> aObservers = new ArrayList<>();

    public Program() {
        for (DayOfWeek day : DayOfWeek.values()) {
            aShows.put(day, NullShow.INSTANCE);
        }
    }

    /* ---------- Subject (observable) part ---------- */

    public void addObserver(ProgramObserver pObserver) {
        if (!aObservers.contains(pObserver)) {
            aObservers.add(pObserver);
        }
    }

    public void removeObserver(ProgramObserver pObserver) {
        aObservers.remove(pObserver);
    }

    /* ---------- Original Program behaviour (+ notifications) ---------- */

    /**
     * @pre pShow != null && !pShow.isNull() && pDay != null
     */
    public void add(Show pShow, DayOfWeek pDay) {
        assert pShow != null && !pShow.isNull() && pDay != null;
        aShows.put(pDay, pShow.copy());
        for (ProgramObserver observer : new ArrayList<>(aObservers)) {
            observer.showAdded(pShow.copy(), pDay);        // push: show + day
        }
    }

    /**
     * Removes the show of the given day. Observers are only notified if
     * there actually was a show to remove.
     *
     * @pre pDay != null
     */
    public void remove(DayOfWeek pDay) {
        assert pDay != null;
        Show removed = aShows.put(pDay, NullShow.INSTANCE);
        if (!removed.isNull()) {
            for (ProgramObserver observer : new ArrayList<>(aObservers)) {
                observer.showRemoved(removed, pDay);       // push: removed show + day
            }
        }
    }

    public void clear() {
        for (DayOfWeek day : DayOfWeek.values()) {
            aShows.put(day, NullShow.INSTANCE);
        }
        for (ProgramObserver observer : new ArrayList<>(aObservers)) {
            observer.programCleared();
        }
    }

    /** @return a copy of the show of the given day (a NullShow if none) */
    public Show get(DayOfWeek pDay) {
        assert pDay != null;
        return aShows.get(pDay).copy();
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
