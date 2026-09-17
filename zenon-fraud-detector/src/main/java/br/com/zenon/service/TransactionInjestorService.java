package br.com.zenon.service;

import br.com.zenon.enums.TransactionType;
import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionCustomer;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TransactionInjestorService {


    public static final int FRAUD_LIMIT = 100_000;

    public List<Transaction> readFile(String fileName) {
        Path path = Path.of(fileName);

        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream().skip(1)
                    .limit(FRAUD_LIMIT)
                    .map(this::parseToTransaction)
                    .toList();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao ler arquivo:" + ex.getMessage());
        }
    }


    private Transaction parseToTransaction(String line) {
        String[] chunks = line.split(",");

        int step = Integer.parseInt(chunks[0]);
        TransactionType transactionType = TransactionType.valueOf(chunks[1]);
        BigDecimal amount = new BigDecimal(chunks[2]);

        TransactionCustomer transactionCustomerOrigin =
                new TransactionCustomer(chunks[3], new BigDecimal(chunks[4]), new BigDecimal(chunks[5]));
        TransactionCustomer transactionCustomerRecipient =
                new TransactionCustomer(chunks[6], new BigDecimal(chunks[7]), new BigDecimal(chunks[8]));

        boolean isFraud = "1".equals(chunks[9]);
        boolean isFlaggedFraud = "1".equals(chunks[10]);
        return new Transaction(step, transactionType, amount, transactionCustomerOrigin, transactionCustomerRecipient, isFraud, isFlaggedFraud);
    }
}
