package com.openplan.common.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "TB_DESIGN")
public class TbDesign {
    @Id
    @Size(max = 14)
    @Column(name = "DESIGN_ID", nullable = false, length = 14)
    private String designId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "CUSTOMER_ID", nullable = false)
    private TbCustomer customer;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.RESTRICT)
    @JoinColumn(name = "PRODUCT_ID", nullable = false)
    private TbProduct product;

    @Size(max = 100)
    @NotNull
    @Column(name = "DESIGN_NAME", nullable = false, length = 100)
    private String designName;

    @NotNull
    @ColumnDefault("0.00")
    @Column(name = "BASE_PREMIUM", nullable = false, precision = 10, scale = 2)
    private BigDecimal basePremium;

    @NotNull
    @ColumnDefault("0.00")
    @Column(name = "TOTAL_PREMIUM", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPremium;

    @Size(max = 20)
    @NotNull
    @ColumnDefault("'PENDING'")
    @Column(name = "DESIGN_STATUS", nullable = false, length = 20)
    private String designStatus;

    @Size(max = 500)
    @Column(name = "PROCESSING_MESSAGE", length = 500)
    private String processingMessage;

    @Column(name = "PROCESSING_START_AT")
    private Instant processingStartAt;

    @Column(name = "PROCESSING_END_AT")
    private Instant processingEndAt;

    @NotNull
    @ColumnDefault("'Y'")
    @Lob
    @Column(name = "IS_ACTIVE", nullable = false)
    private String isActive;

    @NotNull
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "CREATED_AT", nullable = false)
    private Instant createdAt;

    @Size(max = 100)
    @NotNull
    @Column(name = "CREATED_BY", nullable = false, length = 100)
    private String createdBy;

    @NotNull
    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "UPDATED_AT", nullable = false)
    private Instant updatedAt;

    @Size(max = 100)
    @NotNull
    @Column(name = "UPDATED_BY", nullable = false, length = 100)
    private String updatedBy;
}