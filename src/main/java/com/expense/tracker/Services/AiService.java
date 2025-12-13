package com.expense.tracker.Services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.expense.tracker.Repository.transactionRepo;
import com.expense.tracker.ToolCalling.DateTimeTool;
import com.expense.tracker.ToolCalling.addTransactionTool;
import com.expense.tracker.ToolCalling.getExpenseTransactions;
import com.expense.tracker.ToolCalling.getIncomeTransactions;

@Service
public class AiService {
    
    private final ChatClient chatClient;
    private final transactionService transactionService;
    private final transactionRepo transactionRepo;
    
    public AiService(ChatClient chatClient, transactionService transactionService , transactionRepo transactionRepo) {
        this.chatClient = chatClient;
        this.transactionService = transactionService;
        this.transactionRepo = transactionRepo;
    }

    public String getAiResponse(String userInput) {
        
        var response = this.chatClient
                        .prompt(userInput)
                        .tools( new DateTimeTool(), new getIncomeTransactions(transactionService), 
                                new getExpenseTransactions(transactionService), new addTransactionTool(transactionService, transactionRepo))
                        .call().content();
        return  response; // Placeholder response
    }
}
