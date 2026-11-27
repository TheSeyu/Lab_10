import java.time.DayOfWeek;

/**
 * Client code for Exercise 8.7.
 */
public class Demo {

    public static void main(String[] args) {
        Program program = new Program();
        ActivityLogger logger = new ActivityLogger();
        AdditionCounter counter = new AdditionCounter();

        program.addAdditionObserver(logger);   // logger listens to both kinds of event
        program.addRemovalObserver(logger);
        program.addAdditionObserver(counter);  // counter only listens to additions

        program.add(new Movie("Casablanca", 102), DayOfWeek.MONDAY);
        program.add(new Concert("Radiohead", 120), DayOfWeek.WEDNESDAY);

        System.out.println("--- current program ---");
        System.out.print(program);

        program.remove(DayOfWeek.MONDAY);
        System.out.println("--- removing an empty day: no notification ---");
        program.remove(DayOfWeek.MONDAY);

        program.clear();

        System.out.println("--- logger no longer listens to additions ---");
        program.removeAdditionObserver(logger);
        program.add(new Movie("Vertigo", 128), DayOfWeek.FRIDAY);
    }
}
