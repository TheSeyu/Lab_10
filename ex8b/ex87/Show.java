/**
 * A show that can be scheduled in a Program (Exercise 6 model).
 */
public interface Show {

    /** @return a human-readable description of the show */
    String description();

    /** @return an independent copy of this show */
    Show copy();

    /** @return true only for the "null show" that stands for "nothing scheduled" */
    boolean isNull();
}
