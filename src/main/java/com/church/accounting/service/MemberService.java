package com.church.accounting.service;

import com.church.accounting.model.Member;
import com.church.accounting.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.Objects;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    public Member saveMember(Member member) {
        return memberRepository.save(Objects.requireNonNull(member));
    }

    public Member getMemberById(Long id) {
        return memberRepository.findById(Objects.requireNonNull(id)).orElse(null);
    }

    public void deleteMember(Long id) {
        memberRepository.deleteById(Objects.requireNonNull(id));
    }
}
