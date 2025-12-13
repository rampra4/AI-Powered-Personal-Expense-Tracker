package com.expense.tracker.ToolCalling;

import java.time.LocalDate;
import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.expense.tracker.Models.TransactionEntity;
import com.expense.tracker.Services.transactionService;
@Component
public class getExpenseTransactions {

    private transactionService transactionService;
    public getExpenseTransactions(transactionService transactionService) {
        this.transactionService = transactionService;
    }
    
    @Tool(description="Get all expense transactions by the reason of expense, provide reason as input and reason can not be empty")
    public  List<TransactionEntity> getExpenseByReason(String reason) {
         List<TransactionEntity> transactions = transactionService.getExpenseByReason(reason);
        return transactions;
    }

    // @Tool(description = "get total expense transactions from user's provided date to current date")
    // String getExpenseTransactionsFromDate(String date) {
    //     LocalDate parsedDate = LocalDate.parse(date);
    //     var transactions = transactionService.getExpenseTransactionsFromDate(parsedDate);
    //     return "Total transactions from " + date + " to current date: " + transactions.toString();
    // }

    @Tool(description = "Get expense transactions between two dates. Date format can be natural language, YYYY-MM-DD or DD/MM/YYYY.")
    public  List<TransactionEntity> getExpenseTransactionsFromDateToDate(String startDate, String endDate) {

        // Parse Start Date
        LocalDate from = LocalDate.parse(startDate);

        // Parse End Date
        LocalDate to = LocalDate.parse(endDate);

         List<TransactionEntity> transactions = transactionService.getExpenseTransactionsBetweenDates(from, to);

        return transactions;
    }

    @Tool(description = "Get expence transactions by reason. ")
    public  List<TransactionEntity> getExpenseTransactionsByReason(String reason) {

         List<TransactionEntity> transactions = transactionService.getExpenseByReason(reason);

        return transactions;
    }

}
