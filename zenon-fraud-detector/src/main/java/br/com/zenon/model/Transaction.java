package br.com.zenon.model;

import br.com.zenon.enums.TransactionType;

import java.math.BigDecimal;

public record Transaction(Integer step,
                          TransactionType type,
                          BigDecimal amount,
                          TransactionCustomer customerOrigin,
                          TransactionCustomer customerRecipient,
                          boolean isFraud,
                          boolean isFlaggedFraud) {
}
