package su.yuk1chan.warehouse.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import su.yuk1chan.warehouse.dto.PagedResponse;
import su.yuk1chan.warehouse.dto.WarehouseDTO;
import su.yuk1chan.warehouse.entities.Warehouse;
import su.yuk1chan.warehouse.enums.WarehouseSort;
import su.yuk1chan.warehouse.exceptions.NotFoundException;
import su.yuk1chan.warehouse.mapper.WarehouseMapper;
import su.yuk1chan.warehouse.repositories.WarehouseRepository;
import su.yuk1chan.warehouse.repositories.specification.WarehouseSpecification;

@Service
@RequiredArgsConstructor
public class WarehouseService {
    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper warehouseMapper;

    public PagedResponse<WarehouseDTO> getWarehouse(
            Integer page,
            Integer size,
            Long userId,
            String sort) {
        Specification<Warehouse> warehouseSpecification = Specification.where(WarehouseSpecification.userIdFilter(userId));

        WarehouseSort warehouseSort = WarehouseSort.of(sort);

        Sort sorted = Sort.by(
                warehouseSort.getDirection(),
                warehouseSort.getEntityValue()
        );

        Page<Warehouse> warehouses = warehouseRepository.findAll(
                warehouseSpecification,
                PageRequest.of(page, size, sorted)
        );

        return PagedResponse.from(warehouses.map(warehouseMapper::warehouseToWarehouseDTO));
    }

    public Warehouse createNewWarehouse(WarehouseDTO warehouseDTO) {
        return warehouseRepository.save(warehouseMapper.warehouseDTOtoWarehouse(warehouseDTO));
    }

    public Warehouse fullUpdateWarehouseById(Long id, WarehouseDTO warehouseDTO) {
        Warehouse foundWarehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найден склад id: " + id)
        );

        warehouseMapper.fullUpdateWarehouse(warehouseDTO, foundWarehouse);

        return warehouseRepository.save(foundWarehouse);
    }

    public Warehouse partUpdateWarehouseById(Long id, WarehouseDTO warehouseDTO) {
        Warehouse foundWarehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найден склад id: " + id)
        );

        warehouseMapper.partUpdateWarehouse(warehouseDTO, foundWarehouse);

        return warehouseRepository.save(foundWarehouse);
    }

    public void deleteWarehouseById(Long id) {
        Warehouse foundWarehouse = warehouseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Не найден склад id: " + id)
        );

        warehouseRepository.delete(foundWarehouse);
    }
}
