package com.bookstore.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BookRequest {
    @NotBlank private String title;
    @NotBlank private String author;
    private String description;
    @NotNull @DecimalMin("0.0") private BigDecimal price;
    @NotNull @Min(0) private Integer stock;
    private String imageUrl;
}
