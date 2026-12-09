package demo;

import java.security.MessageDigest;

public class Digests {
    byte[] sha256(byte[] data) throws Exception {
        return MessageDigest.getInstance("SHA-256").digest(data);
    }
}
