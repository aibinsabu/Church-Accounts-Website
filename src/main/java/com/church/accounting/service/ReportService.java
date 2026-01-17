package com.church.accounting.service;

import com.church.accounting.model.Transaction;
import com.church.accounting.repository.TransactionRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private TransactionRepository transactionRepository;

    public ByteArrayInputStream exportTransactionsToExcel() throws IOException {
        List<Transaction> transactions = transactionRepository.findAll();

        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Transactions");

            Row headerRow = sheet.createRow(0);
            String[] columns = { "ID", "Date", "Ledger", "Member", "Amount", "Type", "Ref#" };
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
            }

            int rowIdx = 1;
            for (Transaction t : transactions) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(t.getId());
                row.createCell(1).setCellValue(t.getDate().toString());
                row.createCell(2).setCellValue(t.getLedgerAccount() != null ? t.getLedgerAccount().getName() : "");
                row.createCell(3).setCellValue(t.getMember() != null ? t.getMember().getName() : "N/A");
                row.createCell(4).setCellValue(t.getAmount().doubleValue());
                row.createCell(5).setCellValue(t.getType() != null ? t.getType().toString() : "");
                row.createCell(6).setCellValue(t.getReferenceNumber());
            }

            workbook.write(out);
            return new ByteArrayInputStream(out.toByteArray());
        }
    }
}
