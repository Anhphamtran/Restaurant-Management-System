package com.example.shop.payloads;

import com.example.shop.entity.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TableBookingResponseDTO {

    private Long bookingId;

    private String tableName;

    private Integer seatCount;

    private String customerName;

    private String customerPhone;

    private LocalDateTime bookingTime;

    private LocalDateTime endTime;

    private Integer numberOfGuests;

    private BookingStatus status;

    private String note;

    private LocalDateTime createdAt;

    private String updateBy;

    private LocalDateTime updateAt;

    // ===== Thêm =====
    private Long cartId;

    private BigDecimal totalPrice;

    private List<CartItemResponseDTO> cartItems;
}