package com.expense.tracker.Services;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expense.tracker.Models.ExpenseDto;
import com.expense.tracker.Models.IncomeDto;
import com.expense.tracker.Models.TransactionEntity;
import com.expense.tracker.Repository.transactionRepo;

@Service
public class transactionService {
    @Autowired
    private transactionRepo transactionRepo;
    @Autowired
    private ModelMapper modelMapper;

  

    public List<IncomeDto> getIncomeDetails() {
        // List<TransactionEntity> incomeDetail = transactionRepo.findBytypeoftransaction("INCOME");
        List<TransactionEntity> transactions= transactionRepo.findBytypeoftransaction("INCOME");
        return transactions.stream()
            .map(tx -> modelMapper.map(tx, IncomeDto.class))
            .collect(Collectors.toList());
    }

    public List<ExpenseDto> getExpenseDetails() {

        List<TransactionEntity> allTransactions = transactionRepo.findBytypeoftransaction("EXPENSE");
        
        return allTransactions.stream()
            .map(tx -> modelMapper.map(tx, ExpenseDto.class))
            .collect(Collectors.toList());
    }

    public TransactionEntity addIncomeTr(IncomeDto incomeDto) {
        TransactionEntity tr = modelMapper.map(incomeDto , TransactionEntity.class );
        tr.setTypeoftransaction("INCOME");
        transactionRepo.save(tr);

        return tr;
    }

    public TransactionEntity addExpenseTr(ExpenseDto expenseDto) {
         TransactionEntity tr = modelMapper.map(expenseDto , TransactionEntity.class );
        tr.setTypeoftransaction("EXPENSE");
         if(tr.getAmount() > getAmountLeft()){
            return null;
        }

        transactionRepo.save(tr);

        return tr;
    }

    public Double getAmountLeft(){

        double totalInAmount = 0.0;
        List<TransactionEntity> transactions= transactionRepo.findBytypeoftransaction("INCOME");
        for(TransactionEntity tr : transactions){
            totalInAmount += tr.getAmount();
        }

        double totalExAmount = 0.0;
        List<TransactionEntity> transactions2 = transactionRepo.findBytypeoftransaction("EXPENSE");
        for(TransactionEntity tr : transactions2){
            totalExAmount += tr.getAmount();
        }
        if(totalInAmount < totalExAmount){
            return -1.0;
        }
        double totalAmountLeft = totalInAmount - totalExAmount;

        return totalAmountLeft ;
    }

    public List<ExpenseDto> getExpenseTransactionsFromDate(LocalDate localDate) {
        List<TransactionEntity> allTransactions = transactionRepo.findBytypeoftransaction("EXPENSE");
        
        List<TransactionEntity> filteredTransactions = allTransactions.stream()
            .filter(tx -> !tx.getDate().isBefore(localDate))
            .collect(Collectors.toList());
        
        return filteredTransactions.stream()
            .map(tx -> modelMapper.map(tx, ExpenseDto.class))
            .collect(Collectors.toList());
    }

    public List<IncomeDto> getIncomeTransactionsFromDate(LocalDate localDate) {
        List<TransactionEntity> allTransactions = transactionRepo.findBytypeoftransaction("INCOME");
        
        List<TransactionEntity> filteredTransactions = allTransactions.stream()
            .filter(tx -> !tx.getDate().isBefore(localDate))
            .collect(Collectors.toList());
        
        return filteredTransactions.stream()
            .map(tx -> modelMapper.map(tx, IncomeDto.class))
            .collect(Collectors.toList());
    }

    public  List<TransactionEntity> getExpenseByReason(String reason) {
       List<TransactionEntity> allTransactions = transactionRepo.findByReason(reason);
       
       return allTransactions;
    }

    public  List<TransactionEntity> getExpenseTransactionsBetweenDates(LocalDate from, LocalDate to) {
        List<TransactionEntity> allTransactions = transactionRepo.findByDateBetweenAndTypeoftransaction(from, to, "EXPENSE");
       
       return allTransactions;
    }

    public  List<TransactionEntity> getIncomeTransactionsBetweenDates(LocalDate from, LocalDate to) {
        List<TransactionEntity> allTransactions = transactionRepo.findByDateBetweenAndTypeoftransaction(from, to, "INCOME");
       
       return allTransactions;
    }

    // public  List<TransactionEntity> getIncomeTrBySender(String sender) {
    //     List<TransactionEntity> allTransactions = transactionRepo.findBySender(sender);
    //     // double amount = 0;
    //     // for(TransactionEntity tr : allTransactions){
    //     //     amount += tr.getAmount();
    //     // }
       
    //     return allTransactions;
    // }

    public List<TransactionEntity> getIncomeTrBySender(String sender, LocalDate startDate, LocalDate endDate) {
        
        List<TransactionEntity> transactions = transactionRepo.findByDateBetweenAndSender(startDate, endDate, sender);
        return transactions;
    }   


}
