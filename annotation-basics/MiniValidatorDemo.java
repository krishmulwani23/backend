import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MiniValidatorDemo {
    private static void check(String label, StudentForm form) throws IllegalAccessException {
        List<String> errors = MiniValidator.validate(form);
        System.out.println(String.format("%-16s", label + " -> " + errors));
    }
    public static void main(String[] args) throws IllegalAccessException {
        check("valid student", new StudentForm("Riya", 20));
        check("blank name", new StudentForm("   ", 20));
        check("short name", new StudentForm("Ab", 20));
        check("invalid age", new StudentForm("Riya", 10));
    }
}


@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotBlank {}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MinLength {
    int value();
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Range {
    int min();
    int max();
}
class StudentForm {
    @NotBlank
    @MinLength(3)
    String name;

    @Range(min = 17, max = 20)
    int age;

    StudentForm(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class MiniValidator {
    static List<String> validate(Object obj) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        Field[] fields = obj.getClass().getDeclaredFields();
        Arrays.sort(fields, Comparator.comparing(Field::getName));
        for (Field field : fields) {
            field.setAccessible(true);
            Object value = field.get(obj);

            if(field.isAnnotationPresent(NotBlank.class)) {
                if(value == null || value.toString().isBlank()) {
                    errors.add(field.getName() + " must not be blank");
                }
            }

            if(field.isAnnotationPresent(MinLength.class)) {
                int minimumLength = field.getAnnotation(MinLength.class).value();
                if(value != null && !value.toString().isBlank() && value.toString().length() < minimumLength) {
                    errors.add(field.getName() + " must have at least " + minimumLength + " characters");
                }
            }

            if(field.isAnnotationPresent(Range.class)) {
                Range range = field.getAnnotation(Range.class);
                int number = (Integer) value;
                if(number < range.min() || number > range.max()) {
                    errors.add(field.getName() + " must be between " + range.min() + " and " + range.max());
                }
            }
        }

        return errors;
    }
}


@GetRoute("/students")
JSON students() {
    return jsonObj; 
}