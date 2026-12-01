package su.yuk1chan.warehouse.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
public class Warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(
            targetEntity = WarehouseContent.class,
            fetch = FetchType.LAZY,
            mappedBy = "warehouseContent",
            cascade = CascadeType.ALL
    )
    private List<WarehouseContent> warehouseContents;

    @Column(name = "user_id")
    private Long userId;
}
