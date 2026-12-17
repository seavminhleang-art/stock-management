package kh.edu.istad.stockms.mvc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Audited;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "suppliers")
public class Supplier {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false,unique = true,length = 100)
    private String name ;
    @Column(nullable = false,length = 12)
    private String phoneNumber ;
    @Column(nullable = false,unique = true,length = 30)
    private String email;
    @Column(length = 100)
    private String address;
    @Column(nullable = false)
    private Instant createdAt;
    private Instant updatedAt;
   @OneToMany(mappedBy = "supplier")
   private List<Products> productsList ;
}
