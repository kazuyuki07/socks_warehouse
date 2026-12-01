package su.yuk1chan.warehouse.repositories.specification;


import org.springframework.data.jpa.domain.Specification;
import su.yuk1chan.warehouse.entities.Warehouse;

public class WarehouseSpecification {
    public static Specification<Warehouse> userIdFilter(Long userId) {
        return (root, _, builder) ->
                userId == null ? null : builder.equal(root.get("userId"), userId);
    }
}
