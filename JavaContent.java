import java.time.LocalDate;

// Holds short "fact of the day" content for the Home screen.
// (Renamed from HealthContent now that the app's theme is Java Language Learning.)
public class JavaContent {

    private final String[] tips = {
        "Java is platform-independent: code compiles to bytecode that runs on any device with a JVM.",
        "Every Java application needs a main method: public static void main(String[] args).",
        "Java is strongly typed: every variable must have a declared type, like int or String.",
        "Classes are blueprints for objects; an object is an instance created with the new keyword.",
        "An interface defines a contract (method signatures) that a class promises to implement.",
        "Inheritance lets a class reuse fields and methods from a parent class using extends.",
        "Polymorphism means a method can behave differently depending on the object calling it.",
        "Encapsulation means keeping fields private and exposing controlled access via getters/setters.",
        "Method overloading: same method name, different parameter lists, in the same class.",
        "Method overriding: a subclass provides its own version of a method from its parent class."
    };

    public int getTipCount() {
        return tips.length;
    }

    public String getTip(int index) {
        if (index < 0 || index >= tips.length) return "";
        return tips[index];
    }

    // picks a tip based on today's date, so the tip changes every day
    public int getTodayTipIndex() {
        return LocalDate.now().getDayOfYear() % tips.length;
    }
}