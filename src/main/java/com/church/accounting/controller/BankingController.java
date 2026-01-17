package com.church.accounting.controller;

import com.church.accounting.model.BankAccount;
import com.church.accounting.model.FixedDeposit;
import com.church.accounting.service.BankingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/banking")
public class BankingController {

    @Autowired
    private BankingService bankingService;

    @GetMapping
    public String bankingDashboard(Model model) {
        model.addAttribute("bankAccounts", bankingService.getAllBankAccounts());
        model.addAttribute("fixedDeposits", bankingService.getAllFixedDeposits());
        return "banking";
    }

    @GetMapping("/accounts/add")
    public String showAddAccountForm(Model model) {
        model.addAttribute("bankAccount", new BankAccount());
        return "bank-account-form";
    }

    @PostMapping("/accounts/save")
    public String saveAccount(@ModelAttribute BankAccount bankAccount) {
        bankingService.saveBankAccount(bankAccount);
        return "redirect:/banking";
    }

    @GetMapping("/fds/add")
    public String showAddFDForm(Model model) {
        model.addAttribute("fixedDeposit", new FixedDeposit());
        model.addAttribute("bankAccounts", bankingService.getAllBankAccounts());
        return "fd-form";
    }

    @PostMapping("/fds/save")
    public String saveFD(@ModelAttribute FixedDeposit fixedDeposit) {
        bankingService.saveFixedDeposit(fixedDeposit);
        return "redirect:/banking";
    }
}
