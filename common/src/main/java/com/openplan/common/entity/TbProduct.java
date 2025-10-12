package com.openplan.common.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "TB_PRODUCT")
public class TbProduct {
    @Id
    @Size(max = 14)
    @Column(name = "PRODUCT_ID", nullable = false, length = 14)
    private String productId;

    @Size(max = 50)
    @NotNull
    @Column(name = "PRODUCT_CODE", nullable = false, length = 50)
    private String productCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "PRODUCT_NAME", nullable = false, length = 100)
    private String productName;

    @NotNull
    @Column(name = "BASE_PREMIUM", nullable = false, precision = 10, scale = 2)
    private BigDecimal basePremium;

    @Size(max = 500)
    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @ColumnDefault("'Y'")
    @Lob
    @Column(name = "IS_ACTIVE")
    private String isActive;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "CREATED_AT")
    private Instant createdAt;

    @Size(max = 100)
    @NotNull
    @Column(name = "CREATED_BY", nullable = false, length = 100)
    private String createdBy;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "UPDATED_AT")
    private Instant updatedAt;

    @Size(max = 100)
    @Column(name = "UPDATED_BY", length = 100)
    private String updatedBy;

    @OneToMany(mappedBy = "product")
    private List<TbCoverage> availableCoverages;
}