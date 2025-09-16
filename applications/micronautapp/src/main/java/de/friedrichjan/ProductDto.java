package de.friedrichjan;

import io.micronaut.serde.annotation.Serdeable;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Serdeable
/* Sonst:
Internal Server Error: Error encoding object [ProductDto[id=100, name=Wireless Mouse, description=High-quality wireless mouse with excellent reviews., price=265.54, currency=GBP, stockQuantity=437, sku=SKU000100, createdAt=2025-05-27T12:55:35, updatedAt=2025-05-27T12:55:35]] to JSON: No serializable introspection present for type ProductDto. Consider adding Serdeable. Serializable annotate to type ProductDto. Alternatively if you are not in control of the project's source code, you can use @SerdeImport(ProductDto.class) to enable serialization of this type.
 */
public record ProductDto(Integer id, String name, String description, BigDecimal price, String currency,
                         Integer stockQuantity, String sku, LocalDateTime createdAt, LocalDateTime updatedAt) {}
