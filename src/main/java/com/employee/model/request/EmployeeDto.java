package com.employee.model.request;
import com.employee.model.enums.JobType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.*;

public class EmployeeDto {

    @Schema(description = "This is name of Employee !",example = "")
    @NotNull(message = "Name is required!")
    @NotBlank(message = "Name should not be blanked.")
    @Size(min = 3, max = 20, message = "Name must be between 5 and 50 character.")
    @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Name can only contain letters and space.")
    @Column(name = "name")
    private String name;

    @Schema(description = "This is email of Employee !",example = "mohan@gmail.com")
    @NotNull(message = "Email is required!")
    @NotBlank(message = "Email should not be blanked.")
    @Size(min = 5, max = 50, message = "Name must be between 2 and 20 character.")
    @Email(message = "Email address should be valid.")
    @Column(name = "email_address")
    private String emailAddress;

    @Schema(description = "This is designation of Employee !",example = "SOFTWARE ENGINEER")
    @NotNull(message = "Designation is required!")
    @NotBlank(message = "Designation should not be blanked.")
    @Size(min = 5, max = 50, message = "Name must be between 3 and 50 character.")
    @Pattern(regexp = "^[a-zA-Z\\s]*$", message = "Designation can only contain letters and space.")
    @Column(name = "designation")
    private String designation;

    @Schema(description = "This is JobType of Employee !",example = "FULL_TIME or PART_TIME")
    @NotNull(message = "Job Type is required!")
    @Column(name = "job_type")
    private JobType jobType;

    public EmployeeDto() {}
    public EmployeeDto(String designation, String emailAddress, JobType jobType, String name) {
        this.designation = designation;
        this.emailAddress = emailAddress;
        this.jobType = jobType;
        this.name = name;
    }
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getEmailAddress() {return emailAddress;}
    public void setEmailAddress(String emailAddress) {this.emailAddress = emailAddress;}
    public String getDesignation() {return designation;}
    public void setDesignation(String designation) {this.designation = designation;}
    public JobType getJobType() {return jobType;}
    public void setJobType(JobType jobType) {this.jobType = jobType;}
}