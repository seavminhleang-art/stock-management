package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "warehouses")
public class WareHouse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
   private  UUID id ;
    @Column(nullable = false,unique = true,length = 100)
   private String name ;
    @Column(length = 150)
   private String location ;
    @Column(nullable = false)
   private Instant createdAt;
   private Instant updatedAt;
   @OneToMany(mappedBy = "wareHouse")
   private List<Inventory>inventories;
}
