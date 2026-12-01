package su.yuk1chan.warehouse.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@ToString
public class WarehouseDTO {

    @NotNull(message = "Содержание склада не может быть пустым")
    private List<WarehouseContentDTO> warehouseContents;

    @NotNull(message = "ID пользователя не может быть пустым")
    private Long userId;
}
