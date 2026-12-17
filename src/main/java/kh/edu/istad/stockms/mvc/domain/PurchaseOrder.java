package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "purchaseOrders")
public class PurchaseOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id ;
    @Column(nullable = false,unique = true,length = 50)
    private String poNumber;
    @ManyToOne
    private Supplier supplier ;
    @ManyToOne
    private WareHouse wareHouse;
    @ManyToOne
    private User createdBy;
    @Column(nullable = false)
    private BigDecimal totalAmount ;
    @Column(length = 150)
    private String note ;
    @Enumerated(EnumType.STRING)
    private PurchaseOrderStatus status;
    @Column(nullable = false)
    private Instant orderDate;
    private Instant expectedDate ;
    private Instant receivedDate;
    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
@OneToMany(mappedBy = "purchaseOrder")
private List<PurchaseOrderDetail>orderDetails;


}
