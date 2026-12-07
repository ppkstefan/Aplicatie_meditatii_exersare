package service;

import domain.validators.ValidationException;
import domain.validators.Validator;
import domain.Enrollment;
import domain.Teacher;
import domain.Student;
import repository.Repository;

import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class EnrollmentService {
    private final Repository<Integer, Enrollment> enrollmentRepository;
    private final Repository<Integer, Student> studentRepository;
    private final Repository<Integer, Teacher> teacherRepository;
    private final Validator<Enrollment> validator;

    public EnrollmentService(
            Repository<Integer, Enrollment> enrollmentRepository,
            Repository<Integer, Student> studentRepository,
            Repository<Integer, Teacher> teacherRepository,
            Validator<Enrollment> validator
    ){
        this.enrollmentRepository=enrollmentRepository;
        this.studentRepository=studentRepository;
        this.teacherRepository=teacherRepository;
        this.validator=validator;
    }

    //CRUD
    public Enrollment addEnrollment( Integer studentId, Integer teacherId, String subject){
        Enrollment enrollment= new Enrollment(null, studentId, teacherId, subject);
        validator.validate(enrollment);
        validateBusinessRules(null, studentId, teacherId, subject);
        return enrollmentRepository.save(enrollment);
    }

    public boolean updateEnrollment(Integer id, Integer studentId, Integer teacherId, String subject){
        validateId(id);
        Enrollment updatedEnrollment = new Enrollment(id, studentId,teacherId, subject);
        validator.validate(updatedEnrollment);
        validateBusinessRules(id, studentId, teacherId, subject);
        return enrollmentRepository.update(updatedEnrollment);
    }

    public boolean deleteEnrollment(Integer id){
        validateId(id);
        return enrollmentRepository.delete(id);
    }

    public List<Enrollment> findAll(){
        return enrollmentRepository.findAll();
    }

    public Optional<Enrollment> findById(Integer id){
        validateId(id);
        return enrollmentRepository.findById(id);
    }

    //filter
    public List<Enrollment> filterBySubject(String subject) {
        return enrollmentRepository.findAll().stream()
                .filter(e -> e.getSubject().equalsIgnoreCase(subject))
                .toList();
    }

    public List<Enrollment> filterByStudent(Integer studentId) {
        validateId(studentId);
        return enrollmentRepository.findAll().stream()
                .filter(e -> e.getStudentId().equals(studentId))
                .toList();
    }

    public List<Enrollment> filterByTeacher(Integer teacherId) {
        validateId(teacherId);
        return enrollmentRepository.findAll().stream()
                .filter(e -> e.getTeacherId().equals(teacherId))
                .toList();
    }

    //sort
    public List<Enrollment> sortBySubject() {
        return enrollmentRepository.findAll().stream()
                .sorted(Comparator.comparing(Enrollment::getSubject, String.CASE_INSENSITIVE_ORDER)
                        .thenComparingInt(Enrollment::getStudentId))
                .toList();
    }

    private void validateBusinessRules(Integer currentId, Integer currentStudentId, Integer currentTeacherId, String currentSubject){
        studentRepository.findById(currentStudentId)
                .orElseThrow(() -> new ValidationException("Student with ID " + currentStudentId + " does not exist."));
        Teacher teacher =teacherRepository.findById(currentTeacherId)
                .orElseThrow(() -> new ValidationException("Teacher with ID " + currentTeacherId + " does not exist."));

        boolean teacherSubjects = teacher.getSubjects().stream()
                .anyMatch(s->s.equalsIgnoreCase(currentSubject));
        if(!teacherSubjects)
            throw new ValidationException("Teacher " + teacher.getLastName() + " does not teach " + currentSubject + ".");

        boolean duplicate = enrollmentRepository.findAll().stream()
                .anyMatch(e-> !e.getId().equals(currentId) &&
                        e.getStudentId().equals(currentStudentId) &&
                        e.getTeacherId().equals(currentTeacherId) &&
                        e.getSubject().equalsIgnoreCase(currentSubject));
        if(!duplicate)
            throw new IllegalArgumentException("this student is already enrolled with this teacher");
    }

    private void validateId(Integer id){
        if(id == null || id<=0)
            throw new IllegalArgumentException("id cannot be null or below 0");
    }

}
