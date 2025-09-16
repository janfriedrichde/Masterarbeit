package de.friedrichjan.spring;

import java.math.BigDecimal;

public record ProductDto(Integer id, String name, String description, BigDecimal price, String currency,
                         Integer stockQuantity, String sku) {}
