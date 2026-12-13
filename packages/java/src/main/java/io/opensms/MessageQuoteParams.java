package io.opensms;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.Map;

/** Body of the read-only {@code messages.quote} operation. {@code to} and {@code text} are required. */
public final class MessageQuoteParams {

    private final String to;
    private final String text;
    private String senderId;
    private String trafficType;
    private String scheduledAt;

    /**
     * @param to   destination in E.164, for example {@code +254700000012}.
     * @param text message body, 1 to 1600 characters.
     */
    public MessageQuoteParams(String to, String text) {
        this.to = to;
        this.text = text;
    }

    /** @param senderId approved sender ID (sandbox always uses OPENSMS). @return this. */
    public MessageQuoteParams senderId(String senderId) { this.senderId = senderId; return this; }

    /** @param trafficType {@code otp}, {@code transactional} (default) or {@code marketing}. @return this. */
    public MessageQuoteParams trafficType(String trafficType) { this.trafficType = trafficType; return this; }

    /** @param scheduledAt RFC 3339 send time. @return this. */
    public MessageQuoteParams scheduledAt(String scheduledAt) { this.scheduledAt = scheduledAt; return this; }

    /** @param scheduledAt send time, sent as RFC 3339 UTC. @return this. */
    public MessageQuoteParams scheduledAt(Instant scheduledAt) { this.scheduledAt = Wire.rfc3339(scheduledAt); return this; }

    /** @param scheduledAt send time, sent as RFC 3339 UTC. @return this. */
    public MessageQuoteParams scheduledAt(OffsetDateTime scheduledAt) { this.scheduledAt = Wire.rfc3339(scheduledAt); return this; }


    Map<String, Object> toWire() {
        Map<String, Object> m = Wire.map();
        m.put("to", Wire.require(to, "to"));
        m.put("text", Wire.require(text, "text"));
        Wire.put(m, "sender_id", senderId);
        Wire.put(m, "traffic_type", trafficType);
        Wire.put(m, "scheduled_at", scheduledAt);
        return m;
    }
}
