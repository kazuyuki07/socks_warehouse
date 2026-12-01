package su.yuk1chan.warehouse.enums;

import lombok.Getter;
import org.springframework.data.domain.Sort;

import java.util.stream.Stream;

@Getter
public enum WarehouseSort {
    USER_ID_ASC("user_id", "userId"),
    USER_ID_DESC("-user_id", "userId");

    private final String requestValue;
    private final String entityValue;
    private final Sort.Direction direction;

    WarehouseSort(String requestValue, String entityValue) {
        this.requestValue = requestValue;
        this.entityValue = entityValue;
        this.direction = requestValue.startsWith("-") ? Sort.Direction.DESC : Sort.Direction.ASC;
    }

    public static WarehouseSort of(String requestValue) {
        return Stream.of(WarehouseSort.values())
                .filter(e -> e.requestValue.equals(requestValue))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Вид сортировки не найден"));
    }
}

