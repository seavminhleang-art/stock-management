package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "products")

public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    @Column(nullable = false,unique = true,length = 68)
    private String skuCode;
    @Column(nullable = false,length = 100)
    private String name ;
    @Column(nullable = false)
    private BigDecimal priceOut ;
    @Column(nullable = false)
    private BigDecimal unitPrice;
    @Column(length = 250,columnDefinition="TEXT")
    private String description ;
    @Column(nullable = false)
    private Boolean isAvailable;
    private Integer alertQuantity;

    private String unitOfMeasure;


    @ManyToOne
    @JoinColumn(name = "categories_id")
    private Category category ;
    @ManyToOne
    private Supplier supplier ;
    @OneToMany(mappedBy = "products")
    private List<Inventory> inventories ;
}
