package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "purchaseOrderDetails")
public class PurchaseOrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id ;
    @ManyToOne
    private PurchaseOrder purchaseOrder;
    @ManyToOne
    private Products products;
    @Column(nullable = false)
    private Integer qty ;
    @Column(nullable = false)
    private BigDecimal unitCoat ;
    @Column(nullable = false)
    private BigDecimal subTotal;
}
