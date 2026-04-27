package com.example.exercisevalidationq1.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
@AllArgsConstructor
public class Project {
    @NotEmpty(message = "ID should Not be Empty!")
    @Size(min=2)
    private String ID ;
    @NotEmpty(message = "title should Not be Empty!")
    @Size(min=8)
    private String title ;
    @NotEmpty(message = "description should Not be Empty!")
    @Size(min=15)
    private String description;
    @NotEmpty(message = "status should Not be Empty!")
    @Pattern(regexp = "^(Not Started|in Progress|Completed)$", message = "Must be 'Not Started', 'in Progress' or 'Completed'.")
    private String status;
    @NotEmpty(message = "company Name should Not be Empty!")
    @Size(min=6)
    private  String companyName ;
}
