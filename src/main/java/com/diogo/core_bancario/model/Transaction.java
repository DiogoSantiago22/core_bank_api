package com.diogo.core_bancario.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name="transactions")
public class Transaction
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne //Many transaction belong to One Account
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    private Direction direction;

    private LocalDateTime timestamp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "counterparty_account_id")
    private Account counterpartyAccount;

    public Transaction(Account account,BigDecimal amount, TransactionType transactionType, Direction direction){
        this.account= account;
        this.amount = amount;
        this.transactionType = transactionType;
        this.direction = direction;
        this.timestamp = LocalDateTime.now();
    }

    public Transaction(Account account,BigDecimal amount, TransactionType transactionType, Direction direction, Account counterpartyAccount){
        this.account= account;
        this.amount = amount;
        this.transactionType = transactionType;
        this.direction = direction;
        this.timestamp = LocalDateTime.now();
        this.counterpartyAccount = counterpartyAccount;
    }

    public Transaction() {

    }

    public Long getId(){
        return id;
    }
    public Account getAccount(){
        return account;
    }
    public BigDecimal getAmount(){
        return amount;
    }
    public LocalDateTime getTimestamp(){
        return timestamp;
    }
    public TransactionType getTransactionType(){
        return transactionType;
    }
    public Direction getDirection(){return direction;}
    public Account getCounterpartyAccount(){return counterpartyAccount;}

}
