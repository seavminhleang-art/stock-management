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
@Table(name = "inventories")
public class Inventory {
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

    private Instant updateAt ;

}
