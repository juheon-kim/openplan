package com.openplan.common.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "TB_COMMON")
public class TbCommon {
    @Id
    @Size(max = 14)
    @Column(name = "CODE_ID", nullable = false, length = 14)
    private String codeId;

    @Size(max = 50)
    @NotNull
    @Column(name = "CODE_TYPE", nullable = false, length = 50)
    private String codeType;

    @Size(max = 50)
    @NotNull
    @Column(name = "CODE_VALUE", nullable = false, length = 50)
    private String codeValue;

    @Size(max = 100)
    @NotNull
    @Column(name = "CODE_NAME", nullable = false, length = 100)
    private String codeName;

    @Size(max = 500)
    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @Size(max = 50)
    @Column(name = "PARENT_CODE", length = 50)
    private String parentCode;

    @ColumnDefault("0")
    @Column(name = "SORT_ORDER")
    private Integer sortOrder;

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
}