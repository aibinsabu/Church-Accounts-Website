package com.church.accounting.config;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class SchemaFixConfig implements InitializingBean {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void afterPropertiesSet() throws Exception {
        try {
            // Relax constraints on both potential columns to allow nulls
            // This handles the state where one or both might be NOT NULL
            jdbcTemplate.execute("ALTER TABLE transaction ALTER COLUMN category_id DROP NOT NULL");
        } catch (Exception e) {
            // Ignore if column doesn't exist or other error
            System.out.println("SchemaFix: category_id fix skipped: " + e.getMessage());
        }

        try {
            jdbcTemplate.execute("ALTER TABLE transaction ALTER COLUMN ledger_account_id DROP NOT NULL");
        } catch (Exception e) {
            // Ignore
            System.out.println("SchemaFix: ledger_account_id fix skipped: " + e.getMessage());
        }
    }
}
