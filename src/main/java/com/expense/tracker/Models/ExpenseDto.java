package com.expense.tracker.Models;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseDto {
    
    private double amount;
    private String reason;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}
