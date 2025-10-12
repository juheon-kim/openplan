package com.openplan.common.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "TB_COVERAGE")
public class TbCoverage {
    @Id
    @Size(max = 14)
    @Column(name = "COVERAGE_ID", nullable = false, length = 14)
    private String coverageId;

    @Size(max = 50)
    @NotNull
    @Column(name = "COVERAGE_CODE", nullable = false, length = 50)
    private String coverageCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "COVERAGE_NAME", nullable = false, length = 100)
    private String coverageName;

    @Size(max = 14)
    @NotNull
    @Column(name = "PRODUCT_ID", nullable = false, length = 14)
    private String productId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "PRODUCT_ID", insertable = false, updatable = false)
    private TbProduct product;

    @ColumnDefault("0")
    @Column(name = "ADDITIONAL_PREMIUM", precision = 10, scale = 2)
    private BigDecimal additionalPremium;

    @Size(max = 500)
    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @ColumnDefault("'Y'")
    @Lob
    @Column(name = "IS_AVAILABLE")
    private String isAvailable;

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
}