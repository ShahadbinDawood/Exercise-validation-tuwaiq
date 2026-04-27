package com.example.exvalidationq2.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class Event {
    @NotEmpty(message = "ID should Not be Empty!")
    @Size(min = 2)
    private String ID;
    @NotEmpty(message = "description should Not be Empty!")
    @Size(min=15)
    private String description;
    @NotNull(message = "capacity should Not be Empty!")
    @Min(25)
    private int capacity;
    @NotNull(message = "Start date is mandatory")
    @JsonFormat( pattern = "yyyy-MM-dd")
    private Date startDate;
    @NotNull(message = "End date is mandatory")
    @JsonFormat( pattern = "yyyy-MM-dd")
    private Date endDate;
}
