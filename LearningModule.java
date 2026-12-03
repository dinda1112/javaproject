/**
 * Holds the educational content for the "Learn" screen: a set of short
 * lessons that teach the basics of the Java programming language.
 * Implements Browsable so Main.java (or any future screen) can page
 * through the lessons without knowing how they are stored.
 */
public class LearningModule implements Browsable {

    private final String[] titles;
    private final String[] contents;
    private final String[] examples;
    private final String[] imagePaths; // "" if the page has no image

    public LearningModule() {
        titles = new String[] {
            "1. What is Java?",
            "2. Variables & Data Types",
            "3. Operators & Expressions",
            "4. Control Flow (if / switch)",
            "5. Loops",
            "6. Arrays",
            "7. Methods",
            "8. Classes & Objects",
            "9. Interfaces",
            "10. Inheritance",
            "11. Polymorphism & Overriding",
            "12. Encapsulation"
        };

        contents = new String[] {
            "Java is a general-purpose, object-oriented programming language. "
                + "Code is compiled into bytecode, which runs on the Java Virtual "
                + "Machine (JVM) - so the same compiled program can run on Windows, "
                + "macOS, or Linux without changes. This is often summarised as "
                + "\"write once, run anywhere\".",

            "A variable is a named storage location for a value. Java is "
                + "strongly typed, so every variable must be declared with a type, "
                + "such as int (whole numbers), double (decimals), boolean "
                + "(true/false), char (a single character), or String (text).",

            "Operators combine values into expressions. Arithmetic operators "
                + "(+, -, *, /, %) do maths. Comparison operators (==, !=, <, >) "
                + "compare values and produce a boolean. Logical operators "
                + "(&&, ||, !) combine boolean conditions.",

            "Control flow statements let a program make decisions. An if/else "
                + "statement runs different code depending on a condition. A "
                + "switch statement compares one value against several possible "
                + "cases, which is handy when there are more than two outcomes.",

            "Loops repeat a block of code. A for loop is used when the number "
                + "of repetitions is known in advance. A while loop repeats as "
                + "long as a condition stays true. A do-while loop works like "
                + "while, but always runs the body at least once.",

            "An array stores a fixed number of values of the same type in a "
                + "single variable, accessed by index starting at 0. For example, "
                + "int[] scores = {80, 95, 70}; stores three scores, and "
                + "scores[0] is 80.",

            "A method is a named block of code that performs a task and can be "
                + "called by name. Methods can take parameters (inputs) and "
                + "return a value. Writing logic as small methods keeps code "
                + "organised and reusable instead of repeating it everywhere.",

            "A class is a blueprint that describes what an object will have "
                + "(fields) and what it can do (methods). An object is a "
                + "specific instance created from a class using the new keyword. "
                + "Many separate objects can be created from the same class, each "
                + "with its own field values.",

            "An interface defines a contract: a list of method signatures with "
                + "no implementation. A class that implements an interface "
                + "promises to provide real code for every method the interface "
                + "declares. This lets unrelated classes be treated the same way "
                + "by any code that only cares about the interface's methods.",

            "Inheritance lets one class (the subclass) reuse the fields and "
                + "methods of another class (the superclass) using the extends "
                + "keyword. This avoids rewriting shared behaviour and models "
                + "\"is-a\" relationships, such as Dog is an Animal.",

            "Polymorphism means an object can be treated as its parent type "
                + "while still running its own specific behaviour. Method "
                + "overriding is how this happens: a subclass redefines a method "
                + "it inherited, and Java calls the subclass's version at "
                + "runtime even if the code refers to it using the parent type.",

            "Encapsulation means keeping a class's fields private so they "
                + "cannot be changed directly from outside the class, and "
                + "exposing controlled access through public getter and setter "
                + "methods instead. This protects an object's internal state "
                + "from being put into an invalid condition."
        };

        examples = new String[] {
            "public static void main(String[] args) {\n    System.out.println(\"Hello, Java!\");\n}",

            "int age = 20;\ndouble gpa = 3.75;\nboolean isStudent = true;\nString name = \"Ali\";",

            "int total = 5 + 3;          // 8\nboolean pass = total >= 5;  // true\nboolean ok = pass && true;  // true",

            "if (score >= 50) {\n    System.out.println(\"Pass\");\n} else {\n    System.out.println(\"Fail\");\n}",

            "for (int i = 1; i <= 5; i++) {\n    System.out.println(\"Count: \" + i);\n}",

            "int[] scores = {80, 95, 70};\nSystem.out.println(scores[0]); // 80",

            "public int add(int a, int b) {\n    return a + b;\n}\n// called as: add(2, 3) -> 5",

            "public class Student {\n    String name;\n}\n\nStudent s1 = new Student();\ns1.name = \"Ali\";",

            "interface Gamifiable {\n    void addPoints(int points);\n    int getTotalPoints();\n}",

            "class Animal {\n    void makeSound() { System.out.println(\"...\"); }\n}\nclass Dog extends Animal { }",

            "class Dog extends Animal {\n    @Override\n    void makeSound() {\n        System.out.println(\"Woof!\");\n    }\n}",

            "public class Account {\n    private double balance;\n    public double getBalance() { return balance; }\n}"
        };

        imagePaths = new String[] {
            "", "", "", "", "", "",
            "",
            "images/class_object_diagram.png",
            "images/interface_diagram.png",
            "images/inheritance_diagram.png",
            "images/polymorphism_diagram.png",
            ""
        };
    }

    @Override
    public int getPageCount() {
        return titles.length;
    }

    @Override
    public String getPageTitle(int index) {
        if (index < 0 || index >= titles.length) return "";
        return titles[index];
    }

    @Override
    public String getPageContent(int index) {
        if (index < 0 || index >= contents.length) return "";
        return contents[index];
    }

    @Override
    public String getPageExample(int index) {
        if (index < 0 || index >= examples.length) return "";
        return examples[index];
    }

    @Override
    public boolean hasImage(int index) {
        if (index < 0 || index >= imagePaths.length) return false;
        return !imagePaths[index].isEmpty();
    }

    @Override
    public String getImagePath(int index) {
        if (index < 0 || index >= imagePaths.length) return "";
        return imagePaths[index];
    }
}