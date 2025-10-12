package com.openplan.common.dto;

import com.openplan.common.entity.TbCustomer;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link TbCustomer}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbCustomerDto implements Serializable {
    @Size(max = 14)
    String customerId;
    @NotNull
    @Size(max = 100)
    String customerName;
    @NotNull
    @Size(max = 50)
    String customerNo;
    @Size(max = 8)
    String birthDate;
    String gender;
    @Size(max = 20)
    String phoneNumber;
    @Size(max = 100)
    String email;
    @Size(max = 200)
    String address;
    @NotNull
    String isActive;
    @NotNull
    Instant createdAt;
    @NotNull
    @Size(max = 100)
    String createdBy;
    @NotNull
    Instant updatedAt;
    @NotNull
    @Size(max = 100)
    String updatedBy;
}