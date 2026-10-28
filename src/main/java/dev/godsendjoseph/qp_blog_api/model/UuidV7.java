package dev.godsendjoseph.qp_blog_api.model;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.UUID;

/**
 * RFC 9562 UUID version 7: 48-bit Unix millis timestamp + 74 random bits.
 * Time-ordered, so inserts stay near the end of the B-tree index.
 */
public final class UuidV7 {

    private static final SecureRandom RANDOM = new SecureRandom();

    private UuidV7() {}

    public static UUID generate() {
        long millis = Instant.now().toEpochMilli();

        long msb = (millis & 0xFFFFFFFFFFFFL) << 16;   // 48 bits timestamp, 16 bits zeroed
        msb |= 0x7000L;                                 // version 7
        msb |= (RANDOM.nextLong() & 0x0FFFL);           // rand_a: 12 bits

        long lsb = (RANDOM.nextLong() & 0x3FFFFFFFFFFFFFFFL); // 62 bits random
        lsb |= 0x8000000000000000L;                           // variant 10

        return new UUID(msb, lsb);
    }
}
