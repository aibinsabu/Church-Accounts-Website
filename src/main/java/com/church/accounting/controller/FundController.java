package com.church.accounting.controller;

import com.church.accounting.model.Fund;
import com.church.accounting.model.FundContribution;
import com.church.accounting.service.FundService;
import com.church.accounting.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/funds")
public class FundController {

    @Autowired
    private FundService fundService;

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String fundDashboard(Model model) {
        model.addAttribute("funds", fundService.getAllFunds());
        model.addAttribute("contributions", fundService.getAllContributions());
        return "funds";
    }

    @GetMapping("/add")
    public String showAddFundForm(Model model) {
        model.addAttribute("fund", new Fund());
        return "fund-form";
    }

    @PostMapping("/save")
    public String saveFund(@ModelAttribute Fund fund) {
        fundService.saveFund(fund);
        return "redirect:/funds";
    }

    @GetMapping("/contributions/add")
    public String showAddContributionForm(Model model) {
        model.addAttribute("contribution", new FundContribution());
        model.addAttribute("funds", fundService.getAllFunds());
        model.addAttribute("members", memberService.getAllMembers());
        return "fund-contribution-form";
    }

    @PostMapping("/contributions/save")
    public String saveContribution(@ModelAttribute FundContribution contribution) {
        if (contribution.getDate() == null) {
            contribution.setDate(java.time.LocalDate.now());
        }
        fundService.saveContribution(contribution);
        return "redirect:/funds";
    }
}
