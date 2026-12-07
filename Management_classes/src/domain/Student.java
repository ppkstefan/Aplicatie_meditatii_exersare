package domain;

public class Student extends Entity<Integer>{
    private String lastName;
    private String firstName;
    private int grade;
    private String subject;

    public Student(Integer id, String lastName, String firstName, int grade, String subject){
        super(id);
        this.lastName=lastName;
        this.firstName=firstName;
        this.grade=grade;
        this.subject=subject;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString(){
        return "Student{" +
                "id=" + getId() +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", grade=" + grade +
                ", subject='" + subject + '\'' +
                '}';
    }
}
