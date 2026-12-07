package domain.validators;

import domain.Enrollment;
import java.util.List;
import java.util.ArrayList;

public class EnrollmentValidator implements Validator<Enrollment> {
    @Override
    public void validate(Enrollment enrollment) throws ValidationException{
        if (enrollment == null) {
            throw new ValidationException("Enrollment cannot be null.");
        }

        List<String> errors = new ArrayList<>();

        if (enrollment.getStudentId() == null || enrollment.getStudentId() <= 0) {
            errors.add("Invalid student ID.");
        }
        if (enrollment.getTeacherId() == null || enrollment.getTeacherId() <= 0) {
            errors.add("Invalid teacher ID.");
        }
        if (enrollment.getSubject() == null || enrollment.getSubject().isBlank()) {
            errors.add("Subject cannot be empty.");
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(String.join(" ", errors));
        }
    }
}
