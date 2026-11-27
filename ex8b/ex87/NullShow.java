/**
 * Null Object: represents "no show scheduled" for a day of the program.
 * It is stateless, so a single shared instance is enough and copy() returns it.
 */
public final class NullShow implements Show {

    public static final NullShow INSTANCE = new NullShow();

    private NullShow() {
    }

    @Override
    public String description() {
        return "(no show)";
    }

    @Override
    public Show copy() {
        return this;
    }

    @Override
    public boolean isNull() {
        return true;
    }
}
