package com.church.accounting.controller;

import com.church.accounting.service.FinanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @Autowired
    private FinanceService financeService;

    @GetMapping("/")
    public String index() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalIncome", financeService.getTotalIncome());
        model.addAttribute("totalExpense", financeService.getTotalExpense());
        model.addAttribute("netBalance", financeService.getNetBalance());
        model.addAttribute("recentTransactions", financeService.getAllTransactions()); // ideally limit this to top 5

        // Chart Data
        model.addAttribute("incomeStats", financeService.getMonthlyIncomeStats());
        model.addAttribute("expenseStats", financeService.getMonthlyExpenseStats());
        model.addAttribute("expenseBreakdown", financeService.getExpenseBreakdown());
        return "dashboard";
    }
}
