package su.yuk1chan.warehouse.mapper;

import org.mapstruct.*;
import su.yuk1chan.warehouse.dto.WarehouseContentDTO;
import su.yuk1chan.warehouse.dto.WarehouseDTO;
import su.yuk1chan.warehouse.entities.Warehouse;
import su.yuk1chan.warehouse.entities.WarehouseContent;

@Mapper(
        componentModel = "spring",
        builder = @Builder(disableBuilder = true)
)
public interface WarehouseMapper {
    Warehouse warehouseDTOtoWarehouse(WarehouseDTO warehouseDTO);

    WarehouseDTO warehouseToWarehouseDTO(Warehouse warehouse);

    WarehouseContent warehouseContentDTOtoWarehouseContent(WarehouseContentDTO warehouseContentDTO);

    WarehouseContentDTO warehouseContentToWarehouseContentDTO(WarehouseContent warehouseContent);

    void fullUpdateWarehouse(WarehouseDTO warehouseDTO, @MappingTarget Warehouse warehouse);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void partUpdateWarehouse(WarehouseDTO warehouseDTO, @MappingTarget Warehouse warehouse);

    @AfterMapping
    default void setWarehouseReference(@MappingTarget Warehouse warehouse) {
        if (warehouse.getWarehouseContents() != null) {
            warehouse.getWarehouseContents().forEach(warehouseContent -> warehouseContent.setWarehouse(warehouse));
        }
    }
}
