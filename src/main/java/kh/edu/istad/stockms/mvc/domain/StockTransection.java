package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "stockTransections")
public class StockTransection {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id ;
    @ManyToOne
    private Products products ;
    @ManyToOne
    private WareHouse wareHouse;

    @Column(nullable = false)
    private Integer qty ;
    @Column(nullable = false)
    private Instant createdAt ;

    @Enumerated(EnumType.STRING)
    @Column(length = 10,nullable = false)
    private StockTransectionType type;
    @Column(length = 150)
    private String note;
   @Column(nullable = false)
   private String reference ;

}
