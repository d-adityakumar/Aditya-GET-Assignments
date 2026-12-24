package service;

import java.util.concurrent.atomic.AtomicInteger;

public class TokenSequence {
    private final AtomicInteger last = new AtomicInteger();

    public int next() { return last.incrementAndGet(); }
}
