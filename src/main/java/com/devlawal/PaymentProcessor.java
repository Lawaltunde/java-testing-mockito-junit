package com.devlawal;

import java.math.BigDecimal;

public interface PaymentProcessor {
    boolean charge(BigDecimal amount);
}
