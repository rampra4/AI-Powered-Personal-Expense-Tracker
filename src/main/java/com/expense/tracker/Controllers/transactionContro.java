package com.expense.tracker.Controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.expense.tracker.Models.ExpenseDto;
import com.expense.tracker.Models.IncomeDto;
import com.expense.tracker.Models.TransactionEntity;
import com.expense.tracker.Services.transactionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
// @RequestMapping("/api/v1")
public class transactionContro {
    private final transactionService transactionService;


    // @PostMapping("/add-transaction")
    // public TransactionEntity addEntity(@RequestBody TransactionEntity trEntity){
    //     trEntity.setTypeoftransaction(trEntity.getTypeoftransaction().toUpperCase());

    //     transactionService.addEntity(trEntity);
    //     return trEntity;
    // }

    @GetMapping("/index")
    public String index(){
        return "index";
    }

    @GetMapping("/addIncomeTr")
    public String addIncomeTr(Model model){
        model.addAttribute("incomeDto" , new IncomeDto());
        return "addIncomeTr";
    }

    @PostMapping("/add-income-transaction")
    public String addIncomeTr(@ModelAttribute IncomeDto incomeDto){
         transactionService.addIncomeTr(incomeDto); 
         
         return "redirect:/index";
    }


    
    @GetMapping("/addExpenseTr")
    public String addExpenseTr(Model model){
        model.addAttribute("expenseDto" , new ExpenseDto());
        return "addExpenseTr";
    }


    @PostMapping("/add-expense-transaction")
    public String addExpenseTr(@ModelAttribute ExpenseDto expenseDto){
         TransactionEntity tr = transactionService.addExpenseTr(expenseDto); 
         if(tr == null){
            return "redirect:/check-available-amount?error=true";
         }
         return "redirect:/index";
    }

    @GetMapping("/get-income-transaction")
    public String incometracker(Model model){

        List<IncomeDto> incomeDtos =  transactionService.getIncomeDetails();
        model.addAttribute("incomeDto" , incomeDtos);

        return "getAllIncomingTr";
    }

    @GetMapping("/get-expense-transaction")
    public String expensetracker(Model model){
        List<ExpenseDto> expenseDtos =  transactionService.getExpenseDetails();
        model.addAttribute("expenseDto" , expenseDtos);
        return "getAllSpendsTr";
    }

    @GetMapping("/check-available-amount")
    public String checkBalance(@RequestParam(required = false) String error , Model model){
        Double balance = transactionService.getAmountLeft();
        if(error != null && error.equals("true")){
            model.addAttribute("errorMessage" , "You don't have sufficient balance to spend that amount \n or you have missed some income amount"+
                                    " that you get and not added yet .\n"+
                                    "So add that amount first and then try to add expense");
        }
        model.addAttribute("balance" , balance);
        return "check-balance";
    }


    // @GetMapping("getTotalByType/{type}")
    // public String getTotalByType(@PathVariable String type) {
    //     double totalAmount = transactionService.getTotalAmount(type.toUpperCase());
    //     return "Total amount for " + type + ": " + totalAmount;
    // }
    

    //  @GetMapping("/check-available-amount/error")
    // public String showError(Model model){
    //     model.addAttribute("errorMessage" , "You don't have sufficient balance to spend that amount");
    //     Double balance = transactionService.getAmountLeft();
    //     model.addAttribute("balance" , balance);
    //     return "check-balance";
    // }


    

}
