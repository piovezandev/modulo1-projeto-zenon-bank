package br.com.zenon.enums;

public enum TransactionType {

CASH_IN("CASH_IN"), CASH_OUT("CASH_OUT"), PAYMENT("PAYMENT"), DEBIT("DEBIT"), TRANSFER("TRANSFER");

    private String type;

    TransactionType(String type) {
    this.type = type;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
