package domain;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends Entity<Integer> {
    private String lastName;
    private String firstName;
    private List<String> subjects;

    public Teacher(Integer id, String lastname, String firstname, List<String> subjects) {
        super(id);
        this.lastName = lastname;
        this.firstName = firstname;
        this.subjects = subjects;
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

    public List<String> getSubjects() {
        return new ArrayList<>(subjects);
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects != null ? new ArrayList<>(subjects) : new ArrayList<>();
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + getId() +
                ", lastName='" + lastName + '\'' +
                ", firstName='" + firstName + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}
