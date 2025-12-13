package com.expense.tracker.ToolCalling;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import com.expense.tracker.Models.ExpenseDto;
import com.expense.tracker.Models.IncomeDto;
import com.expense.tracker.Models.TransactionEntity;
import com.expense.tracker.Repository.transactionRepo;
import com.expense.tracker.Services.transactionService;
@Component
public class addTransactionTool {

    
    private transactionService transactionService;
    private transactionRepo transactionRepo;
    public addTransactionTool(transactionService transactionService , transactionRepo transactionRepo) {
        this.transactionService =  transactionService;
        this.transactionRepo = transactionRepo;
    }

   

    @Tool(description = "get the remaining amount after expenses")
    public String getRemainingAmount() {
        double amountLeft = transactionService.getAmountLeft();
        return "Remaining Amount: " + amountLeft;
    }

    @Tool(description = "get the total number of transactions by type of transaction income or expense")
    public String getTotalPaymentsByMode(String mode) {
        String total = transactionRepo.findBytypeoftransaction(mode).toString();
        return "Total payments by " + mode + ": " + total;
    }

    @Tool(description = "Add a new transaction of type income")
    void addTransaction(String sender , Double amount , String paymentMode , String date) {
        IncomeDto incomeDto = new IncomeDto();
        incomeDto.setSender(sender);
        incomeDto.setAmount(amount);
        incomeDto.setPaymentMode(paymentMode);
        incomeDto.setDate(java.time.LocalDate.parse(date));
        transactionService.addIncomeTr(incomeDto);

        System.out.println("Income transaction added successfully.");

    }

    @Tool (description = "Add a new transaction of type expense")
    String addExpenseTransaction( String reason, Double amount , String date) {
       
        ExpenseDto expenseDto = new ExpenseDto();
        
        expenseDto.setAmount(amount);
        expenseDto.setReason(reason);
        expenseDto.setDate(java.time.LocalDate.parse(date));
    
        System.out.println("Expense transaction added successfully.");
        TransactionEntity tr =transactionService.addExpenseTr(expenseDto);
        if(tr==null){
            return "Expense transaction failed. Insufficient funds.";
        }
            return "Expense transaction added successfully.";
    }

   



   
    
}