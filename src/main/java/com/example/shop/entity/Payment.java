package com.example.shop.entity;

import com.example.shop.entity.enums.PaymentMethod;
import com.example.shop.entity.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "table_id")
    private RestaurantTable table;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    private String updateBy;

    private String updatedRole;

    @Column(columnDefinition = "LONGTEXT")
    private String cartSnapshot;

    private LocalDateTime updateAt;

    private boolean processing = false;

    private boolean hidden = false;

    public Boolean getProcessing() {
        return processing;
    }

    public Boolean getHidden() {
        return hidden;
    }

    public boolean isProcessing() {
        return processing;
    }

    public boolean isHidden() {
        return hidden;
    }
}