package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Utils {
    static BigDecimal lineRevenue(Order o) {
        return o.getUnitPrice().multiply(BigDecimal.valueOf(o.getQuantity()))
                .setScale(2, RoundingMode.HALF_UP);
    }

    static String trimOrNull(String s) {
        return s == null ? null : s.trim();
    }
}
