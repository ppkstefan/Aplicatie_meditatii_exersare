package domain.validators;

import domain.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentValidator implements Validator<Student>{
    @Override
    public void validate(Student student) throws ValidationException{
        if (student == null) {
            throw new ValidationException("Student cannot be null.");
        }

        List<String> errors = new ArrayList<>();

        if (student.getLastName() == null || student.getLastName().isBlank()) {
            errors.add("Last name cannot be empty.");
        }
        if (student.getFirstName() == null || student.getFirstName().isBlank()) {
            errors.add("First name cannot be empty.");
        }
        if (student.getGrade() < 1 || student.getGrade() > 12) {
            errors.add("Grade must be between 1 and 12.");
        }
        if (student.getSubject() == null || student.getSubject().isBlank()) {
            errors.add("Subject cannot be empty.");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(String.join(" ", errors));
        }
    }
}
