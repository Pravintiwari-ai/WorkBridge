package com.workbridge.entities;

import java.math.BigDecimal;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
public class Payment  extends Base {
	 @OneToOne(optional = false)
	    @JoinColumn(name = "project_id", nullable = false, unique = true)
	    private Project project;

	    @ManyToOne( optional = false)
	    @JoinColumn(name = "payer_id", nullable = false)
	    private User payer;

	    @Column(nullable = false)
	    private BigDecimal amount;

	    @Column(nullable = false, length = 3)
	    private String currency = "INR";

	    @Column(name = "gateway_order_id")
	    private String gatewayOrderId;

	    @Column(name = "gateway_payment_id")
	    private String gatewayPaymentId;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private PaymentStatus status = PaymentStatus.CREATED;
}
