package com.church.accounting.controller;

import com.church.accounting.model.Transaction;
import com.church.accounting.service.FinanceService;
import com.church.accounting.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/transactions")
public class FinanceController {

    @Autowired
    private FinanceService financeService;

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String listTransactions(Model model) {
        model.addAttribute("transactions", financeService.getAllTransactions());
        return "transactions";
    }

    @Autowired
    private com.church.accounting.service.BankingService bankingService;

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("transaction", new Transaction());
        model.addAttribute("ledgerAccounts", financeService.getAllLedgerAccounts());
        model.addAttribute("members", memberService.getAllMembers());
        model.addAttribute("bankAccounts", bankingService.getAllBankAccounts());
        return "transaction-form";
    }

    @PostMapping("/save")
    public String saveTransaction(@ModelAttribute Transaction transaction) {
        if (transaction.getDate() == null) {
            transaction.setDate(java.time.LocalDate.now());
        }
        financeService.saveTransaction(transaction);
        return "redirect:/transactions";
    }
}
