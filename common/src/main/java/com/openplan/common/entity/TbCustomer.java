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
@Table(name = "TB_CUSTOMER")
public class TbCustomer {
    @Id
    @Size(max = 14)
    @Column(name = "CUSTOMER_ID", nullable = false, length = 14)
    private String customerId;

    @Size(max = 100)
    @NotNull
    @Column(name = "CUSTOMER_NAME", nullable = false, length = 100)
    private String customerName;

    @Size(max = 50)
    @NotNull
    @Column(name = "CUSTOMER_NO", nullable = false, length = 50)
    private String customerNo;

    @Size(max = 8)
    @Column(name = "BIRTH_DATE", length = 8)
    private String birthDate;

    @Lob
    @Column(name = "GENDER")
    private String gender;

    @Size(max = 20)
    @Column(name = "PHONE_NUMBER", length = 20)
    private String phoneNumber;

    @Size(max = 100)
    @Column(name = "EMAIL", length = 100)
    private String email;

    @Size(max = 200)
    @Column(name = "ADDRESS", length = 200)
    private String address;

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