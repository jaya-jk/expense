package com.jk.project.ExpenseTracker.controller;

import com.jk.project.ExpenseTracker.model.ExpenseData;
import com.jk.project.ExpenseTracker.service.ExpenseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/expenses")
public class MainController {
    private final ExpenseService expenseService;

    public MainController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping()
    public String getAllExpenses(Model model){

//        List<ExpenseData> expenseData = expenseService.getAllExpenseData().get();
//        System.out.println("output"+ expenseService.getAllExpenseData());
        var result = expenseService.getAllExpenseData().stream()
                .map(ExpenseData::getPrice)
                .reduce(BigDecimal.valueOf(0), BigDecimal::add);

        System.out.println(result);

        model.addAttribute("expenseList", expenseService.getAllExpenseData());
        model.addAttribute("expenseData", new ExpenseData());
        return "index";

    }

    @PostMapping("/add")
    public String addNewExpenses(@ModelAttribute("expenseData") ExpenseData expenseData, RedirectAttributes redirectAttributes){
       var response = expenseService.addNewExpenses(expenseData.setDate(LocalDate.now()));
           var status = response.getBody();
           redirectAttributes.addFlashAttribute("server",status);

        return "redirect:/expenses";
    }

}
