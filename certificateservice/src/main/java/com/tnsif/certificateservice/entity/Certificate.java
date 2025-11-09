package com.tnsif.certificateservice.entity;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certificates")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;
    private String courseName;
    private String institute;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String grade;

    public Certificate() {}

    public Certificate(String studentName, String courseName, String institute,
                       LocalDate issueDate, LocalDate expiryDate, String grade) {
        this.studentName = studentName;
        this.courseName = courseName;
        this.institute = institute;
        this.issueDate = issueDate;
        this.expiryDate = expiryDate;
        this.grade = grade;
    }

    // Getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getInstitute() { return institute; }
    public void setInstitute(String institute) { this.institute = institute; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
}