package demo;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.Stack;
import java.util.StringJoiner;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ProfessionalJavaDemo {

    // static final means this value is shared by all objects and cannot be changed
    private static final String COMPANY_NAME = "CodeCraft";

    // final instance field means this value is assigned once and remains constant for that object
    private final String platform;

    public ProfessionalJavaDemo() {
        this("Java Learning Demo");
    }

    public ProfessionalJavaDemo(String platform) {
        this.platform = platform;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== Professional Java Concepts Demo ===\n");

        // 1. Basic syntax, variables, operators, control flow
        // These primitive types are the foundation of Java because almost every program stores
        // numbers, flags, and characters in one of these forms.
        // byte: 8-bit signed integer. Use it when memory is important and the value range is small.
        byte smallAge = 28;
        // short: 16-bit signed integer. Use it for small numeric values when int is not required.
        short yearCount = 2026;
        // int: 32-bit signed integer. This is the default choice for most whole-number calculations.
        int age = 28;
        // long: 64-bit signed integer. Use it for very large whole numbers such as IDs or timestamps.
        long population = 8_100_000_000L;
        // float: 32-bit decimal number. Use it when memory matters more than precision.
        float taxRate = 18.5f;
        // double: 64-bit decimal number. This is the default choice for most real-number calculations.
        double salary = 65000.75;
        // boolean: only true or false. This is used for conditions, flags, permissions, and decisions.
        boolean isActive = true;
        // char: stores one Unicode character. Use it for single letters, symbols, or grades.
        char grade = 'A';

        // Print the values and the ranges so the purpose of each primitive type is easy to remember.
        System.out.println("byte value: " + smallAge + " | min: " + Byte.MIN_VALUE + " | max: " + Byte.MAX_VALUE);
        System.out.println("short value: " + yearCount + " | min: " + Short.MIN_VALUE + " | max: " + Short.MAX_VALUE);
        System.out.println("int value: " + age + " | min: " + Integer.MIN_VALUE + " | max: " + Integer.MAX_VALUE);
        System.out.println("long value: " + population + " | min: " + Long.MIN_VALUE + " | max: " + Long.MAX_VALUE);
        System.out.println("float value: " + taxRate + " | min: " + Float.MIN_VALUE + " | max: " + Float.MAX_VALUE);
        System.out.println("double value: " + salary + " | min: " + Double.MIN_VALUE + " | max: " + Double.MAX_VALUE);
        System.out.println("boolean value: " + isActive + " | used in conditions and flags");
        System.out.println("char value: " + grade + " | Unicode code: " + (int) grade);

        if (age >= 18 && isActive) {
            System.out.println("Eligible for professional work");
        } else {
            System.out.println("Not eligible");
        }

        switch (grade) {
            case 'A':
                System.out.println("Excellent performance");
                break;
            case 'B':
                System.out.println("Good performance");
                break;
            default:
                System.out.println("Needs improvement");
        }

        for (int i = 1; i <= 3; i++) {
            System.out.println("Loop iteration: " + i);
        }

        int count = 0;
        while (count < 2) {
            System.out.println("While loop count: " + count);
            count++;
        }

        do {
            System.out.println("Do-while loop executed");
            count++;
        } while (count < 3);

        // 2. Strings and common String methods
        // String methods are used everywhere for text processing, validation, and formatting.
        String name = "Ritik";
        String fullName = name + " Sharma";
        int[] scores = {78, 85, 92, 88};
        String text = " Java Core Concepts ";
        System.out.println("Name: " + fullName);
        System.out.println("First score: " + scores[0]);
        System.out.println("Trimmed: " + text.trim());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Length: " + text.length());
        System.out.println("Character at index 2: " + text.charAt(2));
        System.out.println("Contains 'Core': " + text.contains("Core"));
        System.out.println("Index of 'Core': " + text.indexOf("Core"));
        System.out.println("Substring: " + text.substring(2, 10));
        String[] words = text.trim().split("\\s+");
        System.out.println("Split words: " + Arrays.toString(words));
        String joined = String.join(" | ", words);
        System.out.println("Joined words: " + joined);

        StringBuilder builder = new StringBuilder("Hello");
        builder.append(" ").append("Java");
        builder.reverse();
        System.out.println("Builder reversed: " + builder);

        StringJoiner joiner = new StringJoiner(", ", "[", "]");
        joiner.add("A").add("B").add("C");
        System.out.println("Joiner output: " + joiner);

        // 3. Methods and method overloading
        // Overloading lets one method name handle different argument types.
        System.out.println("Sum of ints: " + add(2, 3));
        System.out.println("Sum of doubles: " + add(2.5, 3.5));
        greet("Ritik");
        greet("Ritik", 25);

        // 4. OOP: class, object, constructor, encapsulation
        // Encapsulation hides internal state and exposes safe methods.
        Employee employee = new Employee("Asha", 101, 50000.0, Department.IT);
        employee.displayInfo();
        employee.setSalary(55000.0);
        System.out.println("Updated salary: " + employee.getSalary());

        // 5. Inheritance and polymorphism
        // Inheritance reuses behavior, and polymorphism lets a parent reference use child behavior.
        Manager manager = new Manager("Nikhil", 202, 80000.0, Department.HR, 5);
        manager.displayInfo();
        manager.manageTeam();

        Employee polymorphicEmployee = manager;
        polymorphicEmployee.displayInfo();

        // 6. Abstraction and interfaces
        // Interfaces define contracts that classes implement.
        Workable workable = new Developer("Pooja", 303, 70000.0, Department.IT);
        workable.work();

        // 7. Access modifiers, static, final, and constructors
        // These keywords control visibility and lifecycle of data and objects.
        System.out.println("Company: " + COMPANY_NAME);
        ProfessionalJavaDemo demo = new ProfessionalJavaDemo();
        System.out.println("Platform: " + demo.platform);

        // 8. Exception handling and custom exceptions
        // Java uses exceptions to handle errors in a controlled way.
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException ex) {
            System.out.println("Handled exception: " + ex.getMessage());
        } finally {
            System.out.println("This always runs");
        }

        try {
            validateAge(15);
        } catch (InvalidAgeException ex) {
            System.out.println("Custom exception: " + ex.getMessage());
        }

        // 9. Arrays utilities
        // Arrays class provides many methods for searching, sorting, copying, and filling arrays.
        int[] numbersArray = {5, 2, 8, 1, 3};
        Arrays.sort(numbersArray);
        System.out.println("Sorted array: " + Arrays.toString(numbersArray));
        System.out.println("Binary search index for 3: " + Arrays.binarySearch(numbersArray, 3));
        int[] copiedArray = Arrays.copyOf(numbersArray, numbersArray.length);
        Arrays.fill(copiedArray, 0, 2, 99);
        System.out.println("Filled copy: " + Arrays.toString(copiedArray));

        // 10. Collection API - List
        // Lists are ordered and allow index-based access.
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Spring");
        languages.add("SQL");
        languages.add(0, "Python");
        languages.set(1, "Hibernate");
        languages.remove("SQL");
        languages.removeIf(lang -> lang.length() < 5);
        System.out.println("Languages list: " + languages);
        System.out.println("Contains Java: " + languages.contains("Java"));
        System.out.println("Size: " + languages.size());
        System.out.println("Is empty: " + languages.isEmpty());
        System.out.println("Index of Hibernate: " + languages.indexOf("Hibernate"));
        System.out.println("Last index of Java: " + languages.lastIndexOf("Java"));
        List<String> subList = languages.subList(0, 2);
        System.out.println("Sublist: " + subList);
        String[] languageArray = languages.toArray(new String[0]);
        System.out.println("To array: " + Arrays.toString(languageArray));
        Collections.sort(languages);
        System.out.println("Sorted languages: " + languages);
        Collections.reverse(languages);
        System.out.println("Reversed languages: " + languages);
        Collections.shuffle(languages);
        System.out.println("Shuffled languages: " + languages);

        List<Integer> integerList = new ArrayList<>(Arrays.asList(4, 2, 7, 2, 1));
        Collections.sort(integerList);
        System.out.println("Integer list sorted: " + integerList);
        System.out.println("Max: " + Collections.max(integerList));
        System.out.println("Min: " + Collections.min(integerList));
        System.out.println("Frequency of 2: " + Collections.frequency(integerList, 2));
        Collections.reverse(integerList);
        System.out.println("Reversed integer list: " + integerList);

        // 11. Collection API - Set
        // Sets store unique values and are useful for membership checks.
        Set<String> uniqueNames = new HashSet<>();
        uniqueNames.add("Ravi");
        uniqueNames.add("Ravi");
        uniqueNames.add("Asha");
        uniqueNames.add("Nisha");
        System.out.println("HashSet: " + uniqueNames);
        System.out.println("Contains Asha: " + uniqueNames.contains("Asha"));
        uniqueNames.remove("Nisha");
        System.out.println("After remove: " + uniqueNames);

        Set<String> linkedNames = new LinkedHashSet<>(Arrays.asList("A", "B", "A", "C"));
        System.out.println("LinkedHashSet: " + linkedNames);

        NavigableSet<Integer> treeSet = new TreeSet<>();
        treeSet.add(10);
        treeSet.add(5);
        treeSet.add(20);
        System.out.println("TreeSet: " + treeSet);
        System.out.println("Lower than 10: " + treeSet.lower(10));
        System.out.println("Higher than 10: " + treeSet.higher(10));

        // 12. Collection API - Map
        // Maps store key-value pairs and are used heavily in real-world applications.
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Math", 90);
        marks.put("Science", 88);
        marks.putIfAbsent("Math", 80);
        marks.putIfAbsent("English", 85);
        marks.put("Math", 95);
        marks.getOrDefault("History", 0);
        marks.computeIfAbsent("Chemistry", key -> 78);
        marks.computeIfPresent("Math", (key, value) -> value + 5);
        marks.merge("Science", 2, Integer::sum);
        System.out.println("Marks map: " + marks);
        System.out.println("Math score: " + marks.get("Math"));
        System.out.println("Contains key Science: " + marks.containsKey("Science"));
        System.out.println("Contains value 95: " + marks.containsValue(95));
        System.out.println("Map keys: " + marks.keySet());
        System.out.println("Map values: " + marks.values());
        marks.forEach((key, value) -> System.out.println("Entry: " + key + " -> " + value));

        // 13. Collection API - Queue, Deque, Stack
        // These structures model FIFO/LIFO behavior and are common in algorithms and workflows.
        Queue<String> taskQueue = new LinkedList<>();
        taskQueue.offer("Task 1");
        taskQueue.offer("Task 2");
        System.out.println("Queue poll: " + taskQueue.poll());
        System.out.println("Queue peek: " + taskQueue.peek());

        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Start");
        deque.addLast("End");
        System.out.println("Deque first: " + deque.removeFirst());
        System.out.println("Deque last: " + deque.removeLast());

        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("Stack pop: " + stack.pop());
        System.out.println("Stack peek: " + stack.peek());

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(50);
        priorityQueue.offer(10);
        priorityQueue.offer(30);
        System.out.println("Priority queue poll: " + priorityQueue.poll());

        // 14. Iterators and loops over collections
        // Iterators are useful when you need to traverse collections explicitly.
        List<String> names = new ArrayList<>(Arrays.asList("Asha", "Nikhil", "Pooja"));
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            System.out.println("Iterator item: " + iterator.next());
        }

        // 15. Generics and functional interfaces
        // Generics make code reusable and type-safe; functional interfaces support lambdas.
        Box<String> stringBox = new Box<>("Hello Generic World");
        System.out.println(stringBox.getValue());

        Predicate<Integer> isEven = n -> n % 2 == 0;
        Consumer<String> printMessage = System.out::println;
        System.out.println("Is 4 even? " + isEven.test(4));
        printMessage.accept("Functional interface example");

        // 16. Lambda expressions and Streams
        // Streams help process data in a clean and expressive way.
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        List<Integer> squaredNumbers = numbers.stream()
                .map(n -> n * n)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Squared numbers: " + squaredNumbers);

        // 17. Multithreading
        // Threads allow code to run independently and are useful for parallel tasks.
        AtomicInteger counter = new AtomicInteger(0);
        Thread thread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.incrementAndGet();
            }
        });
        thread.start();
        try {
            thread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
        System.out.println("Counter after thread: " + counter.get());

        // 18. File I/O and try-with-resources
        // try-with-resources guarantees that files are closed safely after use.
        try {
            Path filePath = Files.createTempFile("java-demo", ".txt");
            try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
                writer.write("Java file handling demo");
            }
            System.out.println("File content: " + Files.readString(filePath));
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            System.out.println("File I/O error: " + e.getMessage());
        }

        // 19. Date and time
        // The modern date/time API is safer and more readable than older date classes.
        LocalDate today = LocalDate.now();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("Today: " + today);
        System.out.println("Current time: " + now.format(formatter));

        // 20. Optional, Objects, UUID, regex, wrappers
        // These utilities help with null-safe code, validation, IDs, and pattern matching.
        Optional<String> optionalName = Optional.of("Java");
        optionalName.map(String::toUpperCase).ifPresent(value -> System.out.println("Optional value: " + value));

        String maybeNull = null;
        String safeValue = Objects.requireNonNullElse(maybeNull, "Unknown");
        System.out.println("Safe value: " + safeValue);

        UUID uniqueId = UUID.randomUUID();
        System.out.println("UUID: " + uniqueId);

        Pattern pattern = Pattern.compile("\\b[A-Z][a-z]+\\b");
        Matcher matcher = pattern.matcher("Ritik Java Spring");
        while (matcher.find()) {
            System.out.println("Regex match: " + matcher.group());
        }

        Integer parsedInt = Integer.parseInt("100");
        Double parsedDouble = Double.parseDouble("45.6");
        System.out.println("Parsed int: " + parsedInt + " | Parsed double: " + parsedDouble);
        System.out.println("Is digit: " + Character.isDigit('5'));
        System.out.println("Value of: " + String.valueOf(123));

        // 21. Annotations, inner classes, enums, and comparable sorting
        // These features are common in enterprise Java applications and frameworks.
        AnnotatedClass annotatedClass = new AnnotatedClass();
        System.out.println("Annotation value: " + annotatedClass.getClass().getAnnotation(MyAnnotation.class).value());

        OuterClass outerClass = new OuterClass();
        OuterClass.Inner inner = outerClass.new Inner();
        inner.show();

        Department department = Department.IT;
        System.out.println("Department code: " + department.getCode());

        List<Person> people = new ArrayList<>();
        people.add(new Person("Zoya", 31));
        people.add(new Person("Anil", 27));
        people.sort(Comparator.comparingInt(Person::getAge));
        System.out.println("Sorted people: " + people);

        // 22. equals() and hashCode()
        // These methods define how objects are compared for logical equality and how they behave in hash-based collections.
        Person samePersonOne = new Person("Mira", 29);
        Person samePersonTwo = new Person("Mira", 29);
        System.out.println("equals() result: " + samePersonOne.equals(samePersonTwo));
        Set<Person> personSet = new HashSet<>();
        personSet.add(samePersonOne);
        personSet.add(samePersonTwo);
        System.out.println("HashSet size with equal people: " + personSet.size());

        // 23. Serialization and deserialization
        // Serialization converts an object into bytes, and deserialization reconstructs the object from those bytes.
        SerializableStudent student = new SerializableStudent("Neha", 22, "secret-pass");
        byte[] serializedStudent = serializeToBytes(student);
        SerializableStudent restoredStudent = deserializeFromBytes(serializedStudent);
        System.out.println("Original student: " + student);
        System.out.println("Restored student: " + restoredStudent);
        System.out.println("Serialized byte size: " + serializedStudent.length);

        // 24. Reflection
        // Reflection lets you inspect classes, fields, methods, and constructors at runtime.
        Person reflectivePerson = new Person("Kabir", 26);
        Class<?> personClass = reflectivePerson.getClass();
        System.out.println("Class name: " + personClass.getName());
        for (Field field : personClass.getDeclaredFields()) {
            System.out.println("Field: " + Modifier.toString(field.getModifiers()) + " " + field.getType().getSimpleName() + " " + field.getName());
        }
        for (Method method : personClass.getDeclaredMethods()) {
            System.out.println("Method: " + method.getName());
        }
        Field nameField = personClass.getDeclaredField("name");
        nameField.setAccessible(true);
        System.out.println("Private field name via reflection: " + nameField.get(reflectivePerson));
        Constructor<Person> personConstructor = Person.class.getDeclaredConstructor(String.class, int.class);
        Person reflectedPerson = personConstructor.newInstance("Isha", 24);
        System.out.println("Constructed with reflection: " + reflectedPerson);

        // 25. JDBC example template
        // JDBC is used to connect Java applications to relational databases through a standard API.
        // A real run needs a JDBC driver and a valid database URL, so this demo prints the usual flow instead.
        printJdbcExample();

        // 26. Immutable collections
        // Immutable collections cannot be changed after creation, which makes code safer and easier to reason about.
        List<String> immutableList = List.of("Java", "JDBC", "Reflection");
        Set<String> immutableSet = Set.of("Read", "Write", "Execute");
        Map<String, Integer> immutableMap = Map.of("A", 1, "B", 2, "C", 3);
        System.out.println("Immutable list: " + immutableList);
        System.out.println("Immutable set: " + immutableSet);
        System.out.println("Immutable map: " + immutableMap);
        List<String> sourceList = new ArrayList<>(Arrays.asList("Alpha", "Beta"));
        List<String> unmodifiableView = Collections.unmodifiableList(sourceList);
        sourceList.add("Gamma");
        System.out.println("Unmodifiable view after source change: " + unmodifiableView);

        // 27. Keyword reference guide
        // This block is a compact revision sheet for the most important Java keywords and reserved words.
        printKeywordGuide();

        System.out.println("\nAll core and professional Java concepts demonstrated.");
    }

    private static void printKeywordGuide() {
        Map<String, String> keywordGuide = new LinkedHashMap<>();
        keywordGuide.put("package", "Defines the namespace for this source file.");
        keywordGuide.put("import", "Brings classes or static members into scope.");
        keywordGuide.put("class", "Declares a concrete class.");
        keywordGuide.put("interface", "Declares a contract that classes can implement.");
        keywordGuide.put("enum", "Declares a fixed set of constants.");
        keywordGuide.put("abstract", "Marks a class or method as incomplete and meant to be extended.");
        keywordGuide.put("extends", "Declares inheritance from a class or interface.");
        keywordGuide.put("implements", "Declares that a class provides interface behavior.");
        keywordGuide.put("public", "Makes a type or member visible from anywhere.");
        keywordGuide.put("private", "Makes a member visible only inside its own class.");
        keywordGuide.put("protected", "Makes a member visible to subclasses and same-package code.");
        keywordGuide.put("static", "Belongs to the class instead of an object instance.");
        keywordGuide.put("final", "Prevents reassignment, overriding, or inheritance depending on usage.");
        keywordGuide.put("void", "Means a method returns nothing.");
        keywordGuide.put("this", "Refers to the current object.");
        keywordGuide.put("super", "Refers to the parent class part of the current object.");
        keywordGuide.put("new", "Creates a new object or array.");
        keywordGuide.put("return", "Sends a value back from a method.");
        keywordGuide.put("if", "Starts a conditional branch.");
        keywordGuide.put("else", "Provides the alternate branch of a condition.");
        keywordGuide.put("switch", "Selects one branch from many choices.");
        keywordGuide.put("case", "Represents one branch inside a switch.");
        keywordGuide.put("default", "Runs when no switch case matches.");
        keywordGuide.put("for", "Repeats code when the loop count is known.");
        keywordGuide.put("while", "Repeats code while a condition stays true.");
        keywordGuide.put("do", "Starts a do-while loop that always runs at least once.");
        keywordGuide.put("break", "Leaves a loop or switch early.");
        keywordGuide.put("continue", "Skips the rest of the current loop iteration.");
        keywordGuide.put("try", "Starts a block that may throw exceptions.");
        keywordGuide.put("catch", "Handles an exception.");
        keywordGuide.put("finally", "Runs after try/catch whether or not an exception happens.");
        keywordGuide.put("throw", "Manually throws an exception object.");
        keywordGuide.put("throws", "Declares that a method may throw an exception.");
        keywordGuide.put("assert", "Checks assumptions during debugging or testing.");
        keywordGuide.put("instanceof", "Checks the runtime type of an object.");
        keywordGuide.put("synchronized", "Protects a block or method with a monitor lock.");
        keywordGuide.put("volatile", "Ensures the latest field value is visible across threads.");
        keywordGuide.put("transient", "Excludes a field from default serialization.");
        keywordGuide.put("native", "Declares a method implemented outside Java.");
        keywordGuide.put("strictfp", "Forces strict floating-point behavior.");
        keywordGuide.put("true", "Boolean true literal.");
        keywordGuide.put("false", "Boolean false literal.");
        keywordGuide.put("null", "No object reference.");
        keywordGuide.put("const", "Reserved but not used in Java.");
        keywordGuide.put("goto", "Reserved but not used in Java.");
        keywordGuide.put("byte", "8-bit signed integer.");
        keywordGuide.put("short", "16-bit signed integer.");
        keywordGuide.put("int", "32-bit signed integer.");
        keywordGuide.put("long", "64-bit signed integer.");
        keywordGuide.put("float", "32-bit floating-point number.");
        keywordGuide.put("double", "64-bit floating-point number.");
        keywordGuide.put("char", "Single Unicode character.");
        keywordGuide.forEach((keyword, meaning) -> System.out.println(keyword + " -> " + meaning));
        System.out.println();
    }

    private static int add(int a, int b) {
        return a + b;
    }

    private static double add(double a, double b) {
        return a + b;
    }

    private static void greet(String name) {
        System.out.println("Hello, " + name);
    }

    private static void greet(String name, int age) {
        System.out.println("Hello, " + name + ". You are " + age + " years old.");
    }

    private static int divide(int a, int b) {
        return a / b;
    }

    private static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        }
        System.out.println("Age is valid");
    }

    private static void printJdbcExample() {
        System.out.println("JDBC flow:");
        System.out.println("1. Load or let the driver auto-register.");
        System.out.println("2. Open a Connection with DriverManager.getConnection(url, user, password).");
        System.out.println("3. Create a PreparedStatement for parameterized SQL.");
        System.out.println("4. Execute the query or update.");
        System.out.println("5. Read the ResultSet and close resources.");
        System.out.println("Example SQL: SELECT id, name FROM students WHERE id = ?");
        System.out.println("Typical code: try (Connection con = DriverManager.getConnection(...); PreparedStatement ps = con.prepareStatement(...)) { ... }");
    }

    private static byte[] serializeToBytes(SerializableStudent student) throws IOException {
        try (ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
             ObjectOutputStream objectStream = new ObjectOutputStream(byteStream)) {
            objectStream.writeObject(student);
            objectStream.flush();
            return byteStream.toByteArray();
        }
    }

    private static SerializableStudent deserializeFromBytes(byte[] data) throws IOException, ClassNotFoundException {
        try (ByteArrayInputStream byteStream = new ByteArrayInputStream(data);
             ObjectInputStream objectStream = new ObjectInputStream(byteStream)) {
            return (SerializableStudent) objectStream.readObject();
        }
    }
}

class Employee {
    private String name;
    private int id;
    private double salary;
    private final Department department;

    public Employee(String name, int id, double salary, Department department) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.department = department;
    }

    public void displayInfo() {
        System.out.println("Employee: " + name + " | ID: " + id + " | Salary: " + salary + " | Dept: " + department);
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

class Manager extends Employee {
    private int teamSize;

    public Manager(String name, int id, double salary, Department department, int teamSize) {
        super(name, id, salary, department);
        this.teamSize = teamSize;
    }

    public void manageTeam() {
        System.out.println("Manager is leading a team of " + teamSize + " members");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Manager team size: " + teamSize);
    }
}

class Developer extends Employee implements Workable {
    public Developer(String name, int id, double salary, Department department) {
        super(name, id, salary, department);
    }

    @Override
    public void work() {
        System.out.println("Developer is coding");
    }
}

interface Workable {
    void work();
}

enum Department {
    IT("IT"), HR("HR"), FINANCE("FINANCE");

    private final String code;

    Department(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}

class Box<T> {
    private T value;

    public Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }
}

class Person implements Comparable<Person> {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(Person other) {
        return Integer.compare(this.age, other.age);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person person = (Person) other;
        return age == person.age && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

strictfp class PrecisionMath {
    public double average(double left, double right) {
        return (left + right) / 2.0;
    }
}

class SessionToken implements Serializable {
    private static final long serialVersionUID = 1L;
    private transient String secret;

    public SessionToken(String secret) {
        this.secret = secret;
    }

    public String revealSecret() {
        return secret;
    }
}

class SerializableStudent implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String name;
    private final int age;
    private transient String password;

    public SerializableStudent(String name, int age, String password) {
        this.name = name;
        this.age = age;
        this.password = password;
    }

    @Override
    public String toString() {
        return "SerializableStudent{name='" + name + "', age=" + age + ", password='" + password + "'}";
    }
}

class NativeBridge {
    private native void nativeHook();

    public String describe() {
        return "native method is declared here to show the keyword usage";
    }
}

class ThreadFlag {
    private volatile boolean running;

    public boolean isRunning() {
        return running;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }
}

class CounterBox {
    private int value;

    public synchronized void increment() {
        value++;
    }

    public int getValue() {
        return value;
    }
}

class OuterClass {
    private String message = "Hello from outer";

    class Inner {
        void show() {
            System.out.println(message);
        }
    }
}

@Retention(RetentionPolicy.RUNTIME)
@interface MyAnnotation {
    String value();
}

@MyAnnotation("sample")
class AnnotatedClass {
}
