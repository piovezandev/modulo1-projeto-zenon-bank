package br.com.zenon;

import br.com.zenon.enums.TransactionType;
import br.com.zenon.model.Transaction;
import br.com.zenon.model.TransactionCustomer;
import br.com.zenon.repository.TransactionListRepository;
import br.com.zenon.repository.TransactionMapRepository;
import br.com.zenon.repository.TransactionRepository;
import br.com.zenon.service.FraudAnalyserService;
import br.com.zenon.service.TransactionInjestorService;
import br.com.zenon.utils.FraudValidatorUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static br.com.zenon.enums.TransactionType.CASH_OUT;
import static br.com.zenon.enums.TransactionType.PAYMENT;

public class Main {
    public static void main(String[] args) {

        Transaction t1 = new Transaction(1, PAYMENT, new BigDecimal("9839.64"), new TransactionCustomer("C1231006815"
                , new BigDecimal("170136.0"), new BigDecimal("160296.36")), new TransactionCustomer("M1979787155", new BigDecimal("0.0")
                , new BigDecimal("0.0")), FraudValidatorUtils.validateFraudValue(0), FraudValidatorUtils.validateFraudValue(0));

        Transaction t2 = new Transaction(743, CASH_OUT, new BigDecimal("850002.52"), new TransactionCustomer("C1280323807"
                , new BigDecimal("850002.52"), new BigDecimal("0.0")), new TransactionCustomer("C873221189", new BigDecimal("6510099.11")
                , new BigDecimal("7360101.63")), FraudValidatorUtils.validateFraudValue(1), FraudValidatorUtils.validateFraudValue(0));

        System.out.println(t1);
        System.out.println(t2);

        TransactionInjestorService transactionInjestorService = new TransactionInjestorService();
        List<Transaction> transactions = transactionInjestorService.readFile("data/PS_20174392719_1491204439457_log.csv");
        transactions.stream().limit(10).forEach(System.out::println);


        System.out.println("---------------------------------------------------------------");
        FraudAnalyserService fraudAnalyserService = new FraudAnalyserService(transactions);
        long countFrauds = fraudAnalyserService.fraudsCounter();
        System.out.println("Total de fraudes:" + countFrauds);

        List<Transaction> highestFrauds = fraudAnalyserService.findHighestValueFrauds(3);
        System.out.println("Top valores fraudes:" );

        highestFrauds
                .stream()
                .map(Transaction::amount)
                .forEach(System.out::println);

        System.out.println("Top 5 clientes supeitos:" );

        List<String> suspiciusClients = fraudAnalyserService.findTopSuspiciusClients(5);
        suspiciusClients.forEach(System.out::println);

        BigDecimal totalLostFrauds = fraudAnalyserService.calculateTotalLostFrauds();
        System.out.println("Prejuizo total:" + totalLostFrauds);

        Map<TransactionType, Long> transactionTypeLongMap = fraudAnalyserService.fraudCounterByType();
        System.out.println("Fraudes por tipo:" + transactionTypeLongMap);

        System.out.println("---------------------------------------------------------------");

        TransactionRepository transactionRepository;

        transactionRepository = new TransactionListRepository(transactions);

        String notFoundOriginName = "C12345";
        transactionRepository.findByOriginName(notFoundOriginName)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Transacao nao encontrada para " + notFoundOriginName));

        String existingOriginName = "C1868032458";

        long startTimeList = System.nanoTime();

        transactionRepository.findByOriginName(existingOriginName)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Transacao nao encontrada para " + existingOriginName));

        long endTimeList = System.nanoTime();
        System.out.println("Tempo de busca - list (ms):"  + (endTimeList - startTimeList) / 1_000_000.0);


        transactionRepository = new TransactionMapRepository(transactions);
        startTimeList = System.nanoTime();
        transactionRepository.findByOriginName(existingOriginName)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Transacao nao encontrada para " + existingOriginName));
        endTimeList = System.nanoTime();
        System.out.println("Tempo de busca - list (ms):"  + (endTimeList - startTimeList) / 1_000_000.0);

    }
}