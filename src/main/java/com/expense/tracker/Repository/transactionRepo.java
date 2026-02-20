package com.expense.tracker.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.expense.tracker.Models.TransactionEntity;
import java.time.LocalDate;

@Repository
public interface transactionRepo extends JpaRepository<TransactionEntity , Long> {

    List<TransactionEntity> findBytypeoftransaction(String string);

    List<TransactionEntity> findBypaymentMode(String paymentMode);

    List<TransactionEntity> findByamount(Double amount);

    List<TransactionEntity> findByDate(LocalDate date);

    List<TransactionEntity> findByReason(String reason);
    List<TransactionEntity> findByDateBetweenAndTypeoftransaction(LocalDate startDate, LocalDate endDate, String type);
    
    List<TransactionEntity> findBySender(String sender);
    List<TransactionEntity> findByDateBetweenAndSender(LocalDate startDate, LocalDate endDate, String sender);
    @Query("SELECT COALESCE(SUM(t.amount), 0) FROM TransactionEntity t WHERE t.typeoftransaction = :type")
    double getTotalAmountBytypeoftransaction(@Param("type") String type);

    

    // List<TransactionEntity> findBytypeOfTransaction(String type);

    // List<TransactionEntity> findBysender(String sender);

    // List<TransactionEntity> findBydate(Date date);
}
