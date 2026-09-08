package br.com.zenon.service;

import br.com.zenon.enums.TransactionType;
import br.com.zenon.model.Transaction;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class FraudAnalyserService {

    private final List<Transaction> transactions;

    public FraudAnalyserService(List<Transaction> transactions){
        Objects.requireNonNull(transactions);
        this.transactions = transactions;
    }

    public long fraudsCounter(){
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .count();
    }

    public List<Transaction> findHighestValueFrauds(int limit){
        return  transactions
                .stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .limit(limit)
                .toList();
    }

    public List<String> findTopSuspiciusClients(int limit){
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .map(p -> p.customerOrigin().name())
                .limit(limit)
                .toList();
    }

    public BigDecimal calculateTotalLostFrauds(){
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO,BigDecimal::add);
    }

   public Map<TransactionType, Long> fraudCounterByType(){
        return transactions
                .stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));
   }
}
