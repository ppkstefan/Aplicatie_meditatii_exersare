package domain;

import java.util.concurrent.TimeoutException;

public class Enrollment extends Entity<Integer>{
    private Integer studentId;
    private Integer teacherId;
    private String subject;

    public Enrollment(Integer id, Integer studentId, Integer teacherId, String subject){
        super(id);
        this.studentId=studentId;
        this.teacherId= teacherId;
        this.subject=subject;
    }
    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "id=" + getId() +
                ", studentId=" + studentId +
                ", teacherId=" + teacherId +
                ", subject='" + subject + '\'' +
                '}';
    }
}
