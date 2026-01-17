package com.church.accounting;

import com.church.accounting.model.*;
import com.church.accounting.repository.LedgerRepository;
import com.church.accounting.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataSeeder {

    @Autowired
    private LedgerRepository ledgerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @org.springframework.context.annotation.Bean
    CommandLineRunner initDatabase() {
        return args -> {
            if (ledgerRepository.count() == 0) {
                ledgerRepository.save(new LedgerAccount("Tithe", TransactionType.INCOME));
                ledgerRepository.save(new LedgerAccount("Offering", TransactionType.INCOME));
                ledgerRepository.save(new LedgerAccount("Donation", TransactionType.INCOME));
                ledgerRepository.save(new LedgerAccount("Building Fund", TransactionType.INCOME));

                ledgerRepository.save(new LedgerAccount("Utilities", TransactionType.EXPENSE));
                ledgerRepository.save(new LedgerAccount("Maintenance", TransactionType.EXPENSE));
                ledgerRepository.save(new LedgerAccount("Salary", TransactionType.EXPENSE));
                ledgerRepository.save(new LedgerAccount("Charity/Outreach", TransactionType.EXPENSE));
                ledgerRepository.save(new LedgerAccount("Office Supplies", TransactionType.EXPENSE));
            }

            if (userRepository.count() == 0) {
                createUser("bishop", "password", Role.BISHOP);
                createUser("priest", "password", Role.PARISH_PRIEST);
                createUser("accountant", "password", Role.ACCOUNTANT);
                createUser("auditor", "password", Role.AUDITOR);
            }
        };
    }

    private void createUser(String username, String rawPassword, Role role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRoles(Set.of(role));
        user.setEnabled(true);
        userRepository.save(user);
    }
}
