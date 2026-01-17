package com.church.accounting.repository;

import com.church.accounting.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
    // Add custom queries here if needed, e.g. findByNameContaining
}
