package su.yuk1chan.warehouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import su.yuk1chan.warehouse.entities.WarehouseContent;

@Repository
public interface WarehouseContentRepository extends JpaRepository<WarehouseContent, Long> {
}
