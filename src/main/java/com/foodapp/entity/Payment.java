package com.foodapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(optional = false)
    @JoinColumn(name = "order_id")
    private OrderEntity order;
    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    public Payment() {}
    public Payment(Long id, OrderEntity order, PaymentMethod paymentMethod, PaymentStatus paymentStatus) {
        this.id = id; this.order = order; this.paymentMethod = paymentMethod; this.paymentStatus = paymentStatus;
    }

    public Long getId() { return id; }
    public OrderEntity getOrder() { return order; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setId(Long id) { this.id = id; }
    public void setOrder(OrderEntity order) { this.order = order; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private OrderEntity order; private PaymentMethod paymentMethod; private PaymentStatus paymentStatus;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder order(OrderEntity o) { this.order = o; return this; }
        public Builder paymentMethod(PaymentMethod m) { this.paymentMethod = m; return this; }
        public Builder paymentStatus(PaymentStatus s) { this.paymentStatus = s; return this; }
        public Payment build() { return new Payment(id, order, paymentMethod, paymentStatus); }
    }
}
