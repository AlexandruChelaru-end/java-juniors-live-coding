package com.bvd.java_fundamentals;

import com.bvd.java_fundamentals.model.Order;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class OrderUtil {

    private OrderUtil() {
    }

    public static List<Order> parseCsvLines(final List<String> lines) {
        if (lines == null )
            return List.of();
        for (String line : lines){
            if(line == null )
                continue;
            String[] p = line.split(",", -1);
            if(p.length !=7)
                continue;
            String orderId = p[0].trim();
            String customerId= p[1].trim();
            String dateStr = p[2].trim();
            String productName = p[3].trim();
            String category = p[4].trim();
            String priceStr = p[5].trim();
            String qtyStr = p[6].trim();
            if (orderId.isEmpty() || customerId.isEmpty() || dateStr.isEmpty()
                    || productName.isEmpty() || category.isEmpty() || priceStr.isEmpty() || qtyStr.isEmpty()){
                contrinue
            }try{
                LocatDate date = LocalDate.parse(dateStr);
                BigDecimal price = new BigDecimal(priceStr);
                int qty = Integer.pareInt(qtyStr);
                if (price.compareTo(BigDecimal.ZERO) < 0 || qty < 0)
                    continue;
                result.add(new Order(orderId, customerId, date, productName, category, price, qty));
            } catch (Exception e) {
            }
        }
        return result;
    }


    public static Map<LocalDate, BigDecimal> revenueByDay(final List<Order> orders) {
        if (orders == null) return Map.of();
        Map<LocalDate, BigDecimal> map = new HashMap<>();
        for (Order o : orders) {
            BigDecimal rev = o.getUnitPrice().multiply(BigDecimal.valueOf(o.getQuantity()));
            map.merge(o.getOrderDate(), rev, BigDecimal::add);
        }
        return map.entrySet().stream()
                .sorted(Map.Entry.<LocalDate, BigDecimal>comparingByKey().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    public static List<Map.Entry<String, BigDecimal>> topProductsByRevenue(final List<Order> orders, final int n) {
        if (orders == null || n <= 0) return List.of();
        Map<String, BigDecimal> revenue = new HashMap<>();
        Map<String, String> display = new HashMap<>();
        for (Order o : orders) {
            String key = o.getProductName().trim().toLowerCase();
            String name = o.getProductName().trim();
            BigDecimal rev = o.getUnitPrice().multiply(BigDecimal.valueOf(o.getQuantity()));
            display.putIfAbsent(key, name);
            revenue.merge(key, rev, BigDecimal::add);
        }
        return revenue.entrySet().stream()
                .sorted((a, b) -> {
                    int c = b.getValue().compareTo(a.getValue());
                    if (c != 0) return c;
                    return display.get(a.getKey()).compareTo(display.get(b.getKey()));
                })
                .limit(n)
                .map(e -> new AbstractMap.SimpleEntry<>(display.get(e.getKey()), e.getValue()))
                .collect(Collectors.toList());

    }

    public static List<String> customersWithCategoryDiversity(final List<Order> orders, final int minCategories) {
        if(orders == null  || minCategories<=0)
            return List.of();
        Map<String, Set<String>> cats = new HashMap<>();
        for (Order o : orders){
            cats.computeIfAbsent(o.getCustomerId(), k -> new HashSet<>()).add(o.getCategory().trim().toLowerCase())
        }
    }

    // find the first product containing a given substring (case-insensitive)
    public static Optional<Order> findFirstProductContaining(final List<Order> orders, final String product) {
        // Write your code here and replace the return statement
        return Optional.empty();
    }
}