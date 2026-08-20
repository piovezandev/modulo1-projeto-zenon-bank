package br.com.zenon;

import br.com.zenon.model.Transaction;
import br.com.zenon.utils.FraudValidatorUtils;

import java.math.BigDecimal;

import static br.com.zenon.enums.TransactionType.CASH_OUT;
import static br.com.zenon.enums.TransactionType.PAYMENT;

public class Main {
    public static void main(String[] args) {

        Transaction t1 = new Transaction(1, PAYMENT, BigDecimal.valueOf(9839.64), "C1231006815"
                , BigDecimal.valueOf(170136.0), BigDecimal.valueOf(160296.36), "M1979787155", BigDecimal.valueOf(0.0)
                , BigDecimal.valueOf(0.0), FraudValidatorUtils.validateFraudValue(0), FraudValidatorUtils.validateFraudValue(0));

        Transaction t2  = new Transaction(743, CASH_OUT, BigDecimal.valueOf(850002.52), "C1280323807"
                , BigDecimal.valueOf(850002.52), BigDecimal.valueOf(0.0), "C873221189", BigDecimal.valueOf(6510099.11)
                , BigDecimal.valueOf(7360101.63), FraudValidatorUtils.validateFraudValue(1), FraudValidatorUtils.validateFraudValue(0));

        IO.println(t1);
        IO.println(t2);
    }
}