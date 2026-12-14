import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class ReflectionBasics {
    public static void main(String[] args) throws Exception {
        Class<?> studentClass = Student.class;

        System.out.println("\n==== (a) Fields and Methods of Student ====");
        for(Field field: studentClass.getDeclaredFields()) {
            System.out.println("Field+ " + field.getType().getSimpleName() + " " + field.getName());
        }

        Method[] methods = studentClass.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));
        for(Method method: methods) {
            System.out.println("method: " + method.getName());
        }

        System.out.println("\n==== (b) Create Object by Reflection ====");
        Constructor<?> constructor = studentClass.getConstructor(String.class, int.class, int.class);
        Object student = constructor.newInstance("Study Link", 17, 89);
        System.out.println("created: " + student.getClass().getName());
        System.out.println("created: " + student.getClass().getSimpleName());

        // (c) Call a method whose name is just a String
        System.out.println("\n=== (c) Call method by named typed as String ===");
        String methodName = "introduce";
        Method introduceMethod = studentClass.getMethod(methodName);
        introduceMethod.invoke(student);

        // (d) Read and Write a private field
        System.out.println("\n=== (d) Private Field: read and Write ===");
        Field marksField = studentClass.getDeclaredField("marks");
        marksField.setAccessible(true);
        System.out.println("marks (read): " + marksField.get(student));
        marksField.set(student, 99);
        System.out.println("marks after write (read): " + marksField.get(student));

        // (e) InvocationTargetException trap
        /*
         * If the called method throws an exception, reflection wraps the error.
         * The real error is inside getCause()
         */
        System.out.println("\n=== (e) InvocationTargetException Trap ===");
        Method failMethod = studentClass.getMethod("failAlways");
        try {
            failMethod.invoke(student);
        } catch(InvocationTargetException e) {
            System.out.println("Caught Wrapper: " + e.getClass().getSimpleName());
            System.out.println("Real Cause: " + e.getCause());
        }

        // (f) NoSuchMethodException when parameter types do not match
        System.out.println("\n=== (f) NoSuchMethodException Trap ===");
        try {
            studentClass.getMethod("addBonus", String.class);
        } catch(NoSuchMethodException e) {
            System.out.println("caught: " + e);
        }
    }
}

class Student {
    public String name;
    public int age;
    private int marks;

    public Student(String name, int age, int marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public void introduce() {
        System.out.println("Hi, I am " + name + ", age " + age);
    }

    public void addBonus(int bonus) {
        marks += bonus;
    }

    public int getMarks() {
        return marks;
    }

    public void failAlways() {
        throw new IllegalStateException("Student is absent");
    }

    private void secretNote() {
        System.out.println("private method");
    }
}