/**
 * Lessons for the Learn screen.
 * The quiz questions use these lesson numbers too.
 *
 * Creator: Pauland Ipa Philip (97768)
 * Tester:  Dinda Shalfa (98731), Charleston Campbell (97313)
 */
public class LearningModule implements Browsable {

    private final String[] titles;
    private final String[] contents;
    private final String[] examples;
    private final String[] imagePaths; // "" if the page has no image

    public LearningModule() {
        titles = new String[] {
            "What is Java?",
            "Variables & Data Types",
            "Operators",
            "If / Else and Switch",
            "Loops",
            "Arrays",
            "Methods",
            "Classes & Objects",
            "Interfaces",
            "Inheritance",
            "Polymorphism & Overriding",
            "Encapsulation"
        };

        contents = new String[] {
            "Java is a programming language used to build apps, games and websites.\n\n"
                + "You write your code in a .java file. The compiler (javac) turns it into "
                + "bytecode. Then the Java Virtual Machine (JVM) runs the bytecode.\n\n"
                + "Because of the JVM, the same program works on Windows, Mac and Linux.\n\n"
                + "Every Java program starts running from the main method.",

            "A variable is like a box with a name on it. It keeps one value.\n\n"
                + "Before using a variable, you say what type of value goes inside:\n"
                + "  int      - whole numbers, like 20\n"
                + "  double   - decimal numbers, like 3.75\n"
                + "  boolean  - only true or false\n"
                + "  char     - one character, like 'A'\n"
                + "  String   - text, like \"Ali\"",

            "Operators let you do maths and compare values.\n\n"
                + "+  -  *  /  work like normal maths.\n"
                + "%  gives the remainder. 10 % 3 is 1, because 10 = 3 + 3 + 3, with 1 left over.\n\n"
                + "==  !=  <  >  compare two values and give true or false.\n\n"
                + "&&  means AND, ||  means OR, !  means NOT.",

            "An if statement lets the program choose what to do.\n\n"
                + "If the condition is true, the first block runs. If not, the else block runs.\n\n"
                + "When one value can have many possible cases (for example the day of the "
                + "week), a switch statement is neater than writing many if statements.",

            "A loop repeats code, so you don't have to copy the same line again and again.\n\n"
                + "for - use it when you know how many times to repeat.\n\n"
                + "while - keeps going as long as the condition is true.\n\n"
                + "do-while - like while, but the code always runs at least once, because "
                + "the condition is checked at the end.",

            "An array keeps many values of the same type in one variable, in a row.\n\n"
                + "Each value has a position number called an index. The index starts at 0, "
                + "not 1.\n\n"
                + "So for scores = {80, 95, 70}, scores[0] is 80 and scores[2] is 70.",

            "A method is a group of steps with a name, so you can use it again and again.\n\n"
                + "You give it inputs (called parameters). It does the work, and can give back "
                + "an answer using return.\n\n"
                + "Two methods can have the same name if their parameters are different. "
                + "This is called overloading.",

            "A class is a blueprint, like the plan for a house.\n\n"
                + "An object is a real thing made from that plan, using the new keyword.\n\n"
                + "One class can make many objects. Each object keeps its own values, like "
                + "two houses from the same plan painted different colours.",

            "An interface is a list of methods that a class promises to have.\n\n"
                + "It only gives the method names, not the code inside them.\n\n"
                + "A class uses the implements keyword to follow an interface. It must then "
                + "write the code for every method in that interface.",

            "Inheritance lets a new class reuse the code of an existing class.\n\n"
                + "The child class uses the extends keyword to get the fields and methods of "
                + "the parent class, and can add its own.\n\n"
                + "Think of it as \"a Dog is an Animal\": a Dog can do everything an Animal "
                + "can, and it can also bark.",

            "Overriding is when a child class writes its own version of a method it got "
                + "from the parent. We write @Override above it.\n\n"
                + "Polymorphism means the same method call can do different things, "
                + "depending on the object.\n\n"
                + "Calling makeSound() on a Dog gives \"Woof!\", but on a Cat it gives \"Meow!\".",

            "Encapsulation means protecting an object's data.\n\n"
                + "The fields are made private, so other classes cannot change them directly.\n\n"
                + "Instead, other classes use public getter and setter methods. A setter can "
                + "check the value first, for example to stop a bank balance going below zero."
        };

        examples = new String[] {
            "public class Hello {\n    public static void main(String[] args) {\n        System.out.println(\"Hello, Java!\");\n    }\n}",

            "int age = 20;\ndouble gpa = 3.75;\nboolean isStudent = true;\nchar grade = 'A';\nString name = \"Ali\";",

            "int left = 10 % 3;           // 1\nboolean pass = 70 >= 50;     // true\nboolean both = pass && true; // true",

            "if (score >= 50) {\n    System.out.println(\"Pass\");\n} else {\n    System.out.println(\"Fail\");\n}",

            "for (int i = 1; i <= 5; i++) {\n    System.out.println(\"Count: \" + i);\n}",

            "int[] scores = {80, 95, 70};\nSystem.out.println(scores[0]); // 80\nSystem.out.println(scores.length); // 3",

            "int add(int a, int b) {\n    return a + b;\n}\n\n// same name, different parameters\ndouble add(double a, double b) {\n    return a + b;\n}",

            "class Student {\n    String name;\n}\n\nStudent s1 = new Student();\ns1.name = \"Ali\";",

            "interface Shape {\n    double area();\n}\n\nclass Square implements Shape {\n    double side = 2;\n\n    public double area() {\n        return side * side;\n    }\n}",

            "class Animal {\n    void eat() {\n        System.out.println(\"Eating\");\n    }\n}\n\nclass Dog extends Animal {\n    void bark() {\n        System.out.println(\"Woof!\");\n    }\n}",

            "class Cat extends Animal {\n    @Override\n    void makeSound() {\n        System.out.println(\"Meow!\");\n    }\n}\n\nAnimal a = new Cat();\na.makeSound();   // Meow!",

            "class Account {\n    private double balance;\n\n    public double getBalance() {\n        return balance;\n    }\n\n    public void deposit(double amount) {\n        if (amount > 0) balance += amount;\n    }\n}"
        };

        imagePaths = new String[] {
            "images/lesson1_java.png",
            "images/lesson2_variables.png",
            "images/lesson3_operators.png",
            "images/lesson4_if_else.png",
            "images/lesson5_loops.png",
            "images/lesson6_arrays.png",
            "images/lesson7_methods.png",
            "images/lesson8_class_object.png",
            "images/lesson9_interface.png",
            "images/lesson10_inheritance.png",
            "images/lesson11_polymorphism.png",
            "images/lesson12_encapsulation.png"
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
