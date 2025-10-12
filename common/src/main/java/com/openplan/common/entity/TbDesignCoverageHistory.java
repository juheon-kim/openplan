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
@Table(name = "TB_DESIGN_COVERAGE_HISTORY")
public class TbDesignCoverageHistory {
    @Id
    @Size(max = 14)
    @Column(name = "DC_HISTORY_ID", nullable = false, length = 14)
    private String dcHistoryId;

    @Size(max = 14)
    @NotNull
    @Column(name = "DESIGN_COVERAGE_ID", nullable = false, length = 14)
    private String designCoverageId;

    @Size(max = 14)
    @NotNull
    @Column(name = "DESIGN_ID", nullable = false, length = 14)
    private String designId;

    @Size(max = 14)
    @NotNull
    @Column(name = "COVERAGE_ID", nullable = false, length = 14)
    private String coverageId;

    @Size(max = 20)
    @NotNull
    @Column(name = "COVERAGE_TYPE", nullable = false, length = 20)
    private String coverageType;

    @NotNull
    @ColumnDefault("0.00")
    @Column(name = "PREMIUM", nullable = false, precision = 10, scale = 2)
    private BigDecimal premium;

    @NotNull
    @ColumnDefault("'Y'")
    @Lob
    @Column(name = "IS_SELECTED", nullable = false)
    private String isSelected;

    @Size(max = 20)
    @NotNull
    @Column(name = "HISTORY_ACTION", nullable = false, length = 20)
    private String historyAction;

    @NotNull
    @Column(name = "CREATED_AT", nullable = false)
    private Instant createdAt;

    @Size(max = 100)
    @NotNull
    @Column(name = "CREATED_BY", nullable = false, length = 100)
    private String createdBy;

    @NotNull
    @Column(name = "UPDATED_AT", nullable = false)
    private Instant updatedAt;

    @Size(max = 100)
    @NotNull
    @Column(name = "UPDATED_BY", nullable = false, length = 100)
    private String updatedBy;
}