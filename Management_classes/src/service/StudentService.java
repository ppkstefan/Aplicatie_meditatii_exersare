package service;

import domain.Enrollment;
import domain.Student;
import domain.validators.Validator;
import domain.validators.ValidationException;
import repository.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.Optional;

public class StudentService {
    private final Repository<Integer, Student> studentRepository;
    private final Repository<Integer, Enrollment> enrollmentRepository;
    private final Validator<Student> validator;

    public StudentService(
            Repository<Integer, Student> studentRepository,
            Repository<Integer, Enrollment> enrollmentRepository,
            Validator<Student> validator
    ) {
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.validator = validator;
    }

    //CRUD
    public Student addStudent(String lastName, String firstName, int grade, String subject){
        Student student= new Student(null, lastName, firstName, grade, subject);
        validator.validate(student);
        return studentRepository.save(student);
    }

    public boolean updateStudent(Integer id, String lastName, String firstName, int grade, String subject){
        validateId(id);
        Student updated = new Student(id,lastName, firstName, grade, subject);
        validator.validate(updated);
        return studentRepository.update(updated);
    }

    public boolean deleteStudent(Integer id){
        validateId(id);
        boolean hasEnrollments = enrollmentRepository.findAll().stream()
                .anyMatch(e -> e.getStudentId().equals(id));
        if (hasEnrollments) {
            throw new ValidationException("Cannot delete student with active enrollments.");
        }
        return studentRepository.delete(id);
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    // FIND
    public Optional<Student> findById(Integer id){
        validateId(id);
        return studentRepository.findById(id);
    }
    public List<Student> serchByName(String keyword){
        String lower = keyword.toLowerCase();
        return studentRepository.findAll().stream()
                .filter(s -> s.getLastName().toLowerCase().contains(lower)
                        || s.getFirstName().toLowerCase().contains(lower))
                .toList();
    }

    // Filter
    public List<Student> filterByGrade(int grade) {
        return studentRepository.findAll().stream()
                .filter(s -> s.getGrade() == grade)
                .toList();
    }

    public List<Student> filterBySubject(String subject) {
        return studentRepository.findAll().stream()
                .filter(s -> s.getSubject().equalsIgnoreCase(subject))
                .toList();
    }

    // --- Sort ---

    public List<Student> sortByName() {
        return studentRepository.findAll().stream()
                .sorted(Comparator.comparing(Student::getLastName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Student::getFirstName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Student> sortByGradeAndName() {
        return studentRepository.findAll().stream()
                .sorted(Comparator.comparingInt(Student::getGrade)
                        .thenComparing(Student::getLastName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Student ID must be a positive integer.");
        }
    }
}
