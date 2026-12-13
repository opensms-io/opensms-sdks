package io.opensms.models;

/** Current SMS pricing and funds. A quote does not send or reserve funds. */
public final class MessageQuote {
    public String encoding;
    public int parts;
    public String currency;
    /** Estimated price per part, as a decimal string. */
    public String pricePerPart;
    /** Estimated total, as a decimal string. */
    public String totalAmount;
    /** Spendable funds as a decimal string, already excluding reservations. */
    public String availableBalance;
    /** Funds already held for other operations, as a decimal string. */
    public String reservedBalance;
    public boolean sufficientFunds;
    public String environment;
}
