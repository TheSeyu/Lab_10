import java.time.DayOfWeek;

/**
 * Client code for Exercise 8.6.
 */
public class Demo {

    public static void main(String[] args) {
        Program program = new Program();
        ProgramObserver observer = new DummyObserver();
        program.addObserver(observer);

        program.add(new Movie("Casablanca", 102), DayOfWeek.MONDAY);
        program.add(new Concert("Radiohead", 120), DayOfWeek.WEDNESDAY);

        System.out.println("--- current program ---");
        System.out.print(program);

        program.remove(DayOfWeek.MONDAY);
        System.out.println("--- removing an empty day: no notification ---");
        program.remove(DayOfWeek.MONDAY);

        program.clear();

        System.out.println("--- observer unregistered, nothing is printed ---");
        program.removeObserver(observer);
        program.add(new Movie("Vertigo", 128), DayOfWeek.FRIDAY);
    }
}
