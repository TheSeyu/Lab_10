/**
 * A movie show.
 */
public class Movie implements Show {

    private final String aTitle;
    private final int aRuntime; // minutes

    public Movie(String pTitle, int pRuntime) {
        aTitle = pTitle;
        aRuntime = pRuntime;
    }

    @Override
    public String description() {
        return "Movie \"" + aTitle + "\" (" + aRuntime + " min)";
    }

    @Override
    public Show copy() {
        return new Movie(aTitle, aRuntime);
    }

    @Override
    public boolean isNull() {
        return false;
    }
}
