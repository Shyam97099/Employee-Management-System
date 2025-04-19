package com.employee.model.entity;

import com.employee.model.enums.JobType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "employee")
public class EmployeeBE {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "This is unique id of Employee !")
    private Long id;
    @NotNull
    @Schema(description = "This is name of Employee !",example = "Mohan Kumar")
    private String name;
    @NotNull
    @Schema(description = "This is email of Employee !",example = "mohan@gmail.com")
    private String emailAddress;
    @NotNull
    @Schema(description = "This is designation of Employee !",example = "SOFTWARE ENGINEER")
    private String designation;
    @Schema(description = "This is JobType of Employee !",example = "FULL_TIME or PART_TIME")
    @Enumerated(EnumType.STRING)
    private JobType jobType;

    public EmployeeBE() {}

    public EmployeeBE(String name, String emailAddress, String designation, JobType jobType) {
        this.name = name;
        this.emailAddress = emailAddress;
        this.designation = designation;
        this.jobType = jobType;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public JobType getJobType() { return jobType; }
    public void setJobType(JobType jobType) { this.jobType = jobType; }

    @Override
    public String toString() {
        return "EmployeeBE{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", emailAddress='" + emailAddress + '\'' +
                ", designation='" + designation + '\'' +
                ", jobType=" + jobType +
                '}';
    }
}
