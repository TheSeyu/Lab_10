/**
 * A concert show.
 */
public class Concert implements Show {

    private final String aArtist;
    private final int aRuntime; // minutes

    public Concert(String pArtist, int pRuntime) {
        aArtist = pArtist;
        aRuntime = pRuntime;
    }

    @Override
    public String description() {
        return "Concert by " + aArtist + " (" + aRuntime + " min)";
    }

    @Override
    public Show copy() {
        return new Concert(aArtist, aRuntime);
    }

    @Override
    public boolean isNull() {
        return false;
    }
}
