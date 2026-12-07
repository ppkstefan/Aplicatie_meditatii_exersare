package domain.validators;

import domain.Teacher;
import java.util.List;
import java.util.ArrayList;

public class TeacherValidator implements Validator<Teacher> {
    public void validate(Teacher teacher) throws ValidationException{
        if(teacher == null)
            throw new ValidationException("Teavcher cannot be null");
        List<String> errors= new ArrayList<>();
        if (teacher.getLastName() == null || teacher.getLastName().isBlank()) {
            errors.add("Last name cannot be empty.");
        }
        if (teacher.getFirstName() == null || teacher.getFirstName().isBlank()) {
            errors.add("First name cannot be empty.");
        }
        if (teacher.getSubjects() == null || teacher.getSubjects().isEmpty()) {
            errors.add("Teacher must have at least one subject.");
        } else {
            boolean hasBlankSubject = teacher.getSubjects().stream()
                    .anyMatch(s -> s == null || s.isBlank());
            if (hasBlankSubject) {
                errors.add("Subject names cannot be blank.");
            }
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(String.join(" ", errors));
        }

    }
}
