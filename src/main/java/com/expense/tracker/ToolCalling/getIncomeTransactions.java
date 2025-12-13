package com.expense.tracker.ToolCalling;

import java.time.LocalDate;
import java.util.List;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.expense.tracker.Models.TransactionEntity;
import com.expense.tracker.Services.transactionService;
@Component
public class getIncomeTransactions {
   
    private transactionService transactionService;

    public getIncomeTransactions(transactionService transactionService) {
        this.transactionService = transactionService;
    }
    
   

    // @Tool(description = "get total Income transactions from user's provided date to current date")
    // String getIncomeTransactionsFromDate(String date) {
    //     var transactions = transactionService.getIncomeTransactionsFromDate(java.time.LocalDate.parse(date));
    //     return "Total transactions from " + date + " to current date: " + transactions.toString();
    // }

    @Tool(description = "Get income transactions between two dates. Date format can be natural language, YYYY-MM-DD or DD/MM/YYYY.")
    public  List<TransactionEntity> getIncomeTransactionsFromDateToDate(String startDate, String endDate) {

        // Parse Start Date
        LocalDate from = LocalDate.parse(startDate);

        // Parse End Date
        LocalDate to = LocalDate.parse(endDate);

         List<TransactionEntity> transactions = transactionService.getIncomeTransactionsBetweenDates(from, to);

        return transactions;
    }

    @Tool(description = "Get Income transations by the sender's name between two dates , if dates are not specified then the return all the transactions")
    public  List<TransactionEntity> getIncomeTransactionsBySender(String sender ,String startDate, String endDate){
        // Parse Start Date
        LocalDate from = LocalDate.parse(startDate);

        // Parse End Date
        LocalDate to = LocalDate.parse(endDate);
         List<TransactionEntity> transactions = transactionService.getIncomeTrBySender(sender , from, to);

        return transactions;
    }
}
