package day01_core_java_selenium.s01_polymorphism;

/**
 * Day 1 | Topic: Core Java OOP | Sub-topic: Compile-Time Polymorphism (Method Overloading)
 *
 * <p>Companion demo to {@link DriverPolymorphismDemo} (runtime polymorphism via interfaces).
 * Shows method overloading where multiple methods share the name {@code getName} with
 * different parameter lists.</p>
 */
public class Sample_Java {

    public static void main(String[] args) {
        Sample_Java sample = new Sample_Java();

        System.out.println(sample.getName());
        System.out.println(sample.getName("Automation Student"));
        System.out.println(sample.getName("Automation Student", 1));
    }

    public String getName() {
        return "Sample_Java";
    }

    public String getName(String name) {
        return name;
    }

    public String getName(String name, int number) {
        return name + " - " + number;
    }
}
