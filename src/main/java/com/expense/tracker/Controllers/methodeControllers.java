package com.expense.tracker.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.expense.tracker.Models.QueryModel;
import com.expense.tracker.Services.AiService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class methodeControllers {

    @Autowired
    public AiService aiService;

 

    @GetMapping("/toolCalling")
    public String toolCalled(@RequestParam String query) {
        return aiService.getAiResponse(query);
    }


    @GetMapping("/CallingAi")
    public String CallinAi(Model model){
        if (!model.containsAttribute("queryModel")) {
            model.addAttribute("queryModel" ,new QueryModel());
        }
        return "CallingAi"; 
    }

    // @PostMapping("/ToolCallingAi")
    // public String ToolCallinAi(@ModelAttribute("queryModel") QueryModel queryModel , Model model, RedirectAttributes redirectAttributes){
    //     // String response = transactionService.callAIService(query);

    //     if(queryModel.getQuery() == null || queryModel.getQuery().isEmpty()){
    //         redirectAttributes.addFlashAttribute("error", "Query cannot be empty");
    //         return "redirect:/CallingAi";
    //     }
    //     String response = aiService.getAiResponse(queryModel.getQuery());
         
       
    //     queryModel.setResponse(response);
    //     model.addAttribute("queryModel" , queryModel);

    //     redirectAttributes.addFlashAttribute("queryModel", queryModel);

    //     return "redirect:/CallingAi";
    // }
    @PostMapping("/ToolCallingAi")
    public String ToolCallinAi(@ModelAttribute("queryModel") QueryModel queryModel,
                            Model model,
                            RedirectAttributes redirectAttributes) {

        // 1. Validate query
        if (queryModel.getQuery() == null || queryModel.getQuery().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Query cannot be empty");
            return "redirect:/CallingAi";
        }

        try {
            // 2. Call AI service safely
            String response = aiService.getAiResponse(queryModel.getQuery());
            queryModel.setResponse(response);

            redirectAttributes.addFlashAttribute("queryModel", queryModel);
            return "redirect:/CallingAi";

        } catch (Exception e) {
            // 3. On ANY error:
            redirectAttributes.addFlashAttribute("error", "Something went wrong: " + e.getMessage());
            redirectAttributes.addFlashAttribute("queryModel", queryModel); // preserve user input

            return "redirect:/CallingAi";
        }
    }

}
