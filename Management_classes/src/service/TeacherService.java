package service;

import domain.Teacher;
import domain.Enrollment;
import domain.validators.ValidationException;
import domain.validators.Validator;
import repository.Repository;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Comparator;

public class TeacherService {
    private final Repository<Integer, Teacher> teacherRepository;
    private final Repository<Integer, Enrollment> enrollmentRepository;
    private final Validator<Teacher> validator;

    public TeacherService(
            Repository<Integer, Teacher> teacherRepository,
            Repository<Integer, Enrollment> enrollmentRepository,
            Validator<Teacher> validator
    ){
        this.teacherRepository=teacherRepository;
        this.enrollmentRepository=enrollmentRepository;
        this.validator=validator;
    }

    public Teacher addTeacher(String lastName, String firstName, List<String> subjects){
        Teacher teacher = new Teacher(null, lastName, firstName, subjects);
        validator.validate(teacher);
        return teacherRepository.save(teacher);
    }
    public boolean updateTeacher(Integer id, String lastName, String firstName, List<String> subjects){
        validateId(id);
        Teacher update= new Teacher(id, lastName, firstName, subjects);
        validator.validate(update);
        return teacherRepository.update(update);
    }
    public boolean deleteTeacher(Integer id){
        validateId(id);
        boolean hasEnrollments= enrollmentRepository.findAll().stream()
                .anyMatch(e -> e.getTeacherId().equals(id));
        if(hasEnrollments)
            throw new ValidationException("Cannot delete teacher because he has an enrollment");
        return teacherRepository.delete(id);
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // --- Search ---

    public Optional<Teacher> findById(Integer id) {
        validateId(id);
        return teacherRepository.findById(id);
    }

    public List<Teacher> searchByName(String keyword) {
        String lower = keyword.toLowerCase();
        return teacherRepository.findAll().stream()
                .filter(t -> t.getLastName().toLowerCase().contains(lower)
                        || t.getFirstName().toLowerCase().contains(lower))
                .toList();
    }

    // --- Filter ---

    public List<Teacher> filterBySubject(String subject) {
        return teacherRepository.findAll().stream()
                .filter(t -> t.getSubjects().stream()
                        .anyMatch(s -> s.equalsIgnoreCase(subject)))
                .toList();
    }

    // --- Sort ---

    public List<Teacher> sortByName() {
        return teacherRepository.findAll().stream()
                .sorted(Comparator.comparing(Teacher::getLastName, String.CASE_INSENSITIVE_ORDER)
                        .thenComparing(Teacher::getFirstName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Teacher> sortBySubjectCount() {
        return teacherRepository.findAll().stream()
                .sorted(Comparator.comparingInt((Teacher t) -> t.getSubjects().size()).reversed()
                        .thenComparing(Teacher::getLastName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    private void validateId(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Teacher ID must be a positive integer.");
        }
    }

}
