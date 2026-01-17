package com.church.accounting.controller;

import com.church.accounting.model.Member;
import com.church.accounting.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String listMembers(Model model) {
        model.addAttribute("members", memberService.getAllMembers());
        return "members";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("member", new Member());
        return "member-form";
    }

    @PostMapping("/save")
    public String saveMember(@ModelAttribute Member member) {
        if (member.getJoinedDate() == null) {
            member.setJoinedDate(java.time.LocalDate.now());
        }
        memberService.saveMember(member);
        return "redirect:/members";
    }
}
