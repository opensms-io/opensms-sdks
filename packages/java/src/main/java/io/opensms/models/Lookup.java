package io.opensms.models;

import java.time.OffsetDateTime;

/** A number lookup. Fields the API omits decode as null. */
public final class Lookup {
    public String id;
    /** Normalized destination, which may be removed by privacy retention. */
    public String to;
    public OffsetDateTime createdAt;
    /** queued, submitting, unknown, completed or failed. */
    public String state;
    public String country;
    /** Carrier name, or null. */
    public String carrier;
    public Boolean ported;
    public Boolean valid;
    /** prefix, hlr or mock. */
    public String source;
    /** Decimal string. */
    public String price;
    public String currency;
    public OffsetDateTime checkedAt;
    /** Most recent qualifying free-repeat deadline, which may have elapsed. */
    public OffsetDateTime freeRepeatUntil;
    public Boolean cached;
    public Boolean fresh;
}
