package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/*
 * Implement the methods below so that the requirements are met.
 */
public class OrderUtil {

    private OrderUtil() {
    }

    // retrieve orders from csv lines
    public static List<Order> parseCsvLines(final List<String> lines) {
        // Write your code here and replace the return statement
        if (lines == null || lines.isEmpty()) return Collections.emptyList();

        return lines.stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(line -> {
                    final String[] parts = line.split(",", -1);
                    if (parts.length != 7) return null;

                    try {
                        final String orderId = Utils.trimOrNull(parts[0]);
                        final String customerId = Utils.trimOrNull(parts[1]);
                        final LocalDate date = LocalDate.parse(Utils.trimOrNull(parts[2]));
                        final String productName = Utils.trimOrNull(parts[3]);
                        final String category = Utils.trimOrNull(parts[4]);
                        final BigDecimal price = new BigDecimal(Utils.trimOrNull(parts[5]));
                        final int quantity = Integer.parseInt(Utils.trimOrNull(parts[6]));

                        if (orderId.isEmpty() || customerId.isEmpty() || productName.isEmpty() || category.isEmpty())
                            return null;
                        if (quantity < 0) return null;

                        return new Order(orderId, customerId, date, productName, category, price, quantity);
                    } catch (Exception e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    // calculate revenue by day
    // revenue = unitPrice * quantity
    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        // Write your code here and replace the return statement
        if (orders == null || orders.isEmpty()) return Collections.emptyMap();

        final Map<LocalDate, BigDecimal> getOrdersByDay = orders.stream()
                .collect(Collectors.toMap(
                        Order::getOrderDate,
                        Utils::lineRevenue,
                        BigDecimal::add
                ));

        return getOrdersByDay.entrySet().stream()
                .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().setScale(2, RoundingMode.HALF_UP),
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    // get top "n" products by revenue
    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {
        // Write your code here and replace the return statement
        if (orders == null || orders.isEmpty() || n <= 0) return List.of();

        final Map<String, BigDecimal> getRevenueByProduct = orders.stream()
                .collect(Collectors.toMap(
                        Order::getProductName,
                        Utils::lineRevenue,
                        BigDecimal::add
                ));

        return getRevenueByProduct.entrySet().stream()
                .sorted((entry1, entry2) -> {
                    int value = entry2.getValue().compareTo(entry1.getValue());
                    return value != 0 ? value :
                            entry1.getKey().compareTo(entry2.getKey());
                })
                .limit(n)
                .map(entry -> Map.entry(entry.getKey(), entry.getValue().setScale(2, RoundingMode.HALF_UP)))
                .collect(Collectors.toList());
    }

    // get customers who ordered products from at least "minCategories" different categories
    public static List<String> customersWithCategoryDiversity(final List<Order> orders, final int minCategories) {
        // Write your code here and replace the return statement
        if (orders == null || orders.isEmpty() || minCategories <= 1) {
            if (orders == null || orders.isEmpty()) return List.of();
        }

        final Map<String, Set<String>> getCategoriesByCustomer = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomerId,
                        Collectors.mapping(Order::getCategory, Collectors.toSet())
                ));

        return getCategoriesByCustomer.entrySet().stream()
                .filter(entry -> entry.getValue().size() >= minCategories)
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());
    }

    // find the first product containing a given substring (case-insensitive)
    public static Optional<Order> findFirstProductContaining(final List<Order> orders, final String product) {
        // Write your code here and replace the return statement
        if (orders == null || orders.isEmpty() || product == null || product.isEmpty()) return Optional.empty();

        return orders.stream()
                .filter(order -> order.getProductName() != null && order.getProductName().toLowerCase().contains(product.toLowerCase()))
                .findFirst();
    }
}
