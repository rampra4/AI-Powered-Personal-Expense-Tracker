package com.expense.tracker.Models;




import java.time.LocalDate;


import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "transaction_tracker")
public class TransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 
    private String typeoftransaction;
    private Double amount ;
    private String reason;
    private String sender;
    private String paymentMode;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}
