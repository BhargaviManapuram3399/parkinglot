package models;

import enums.PaymentMode;

public class Payment extends BaseClass{
    String txn_id;
    double amount;
    PaymentMode mode;
}
