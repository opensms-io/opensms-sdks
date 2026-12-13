package io.opensms.models;

import java.time.OffsetDateTime;

/** The effective workspace price and saved evidence status. */
public final class LookupQuote {
    public String to;
    public String country;
    /** Decimal string. */
    public String price;
    public String currency;
    public boolean cached;
    public boolean fresh;
    public OffsetDateTime checkedAt;
    /** Deadline for a free repeat in the same workspace, or null. */
    public OffsetDateTime freeRepeatUntil;
    public boolean available;
    /** Neutral reason when the lookup is unavailable, or null. */
    public String reason;
}
