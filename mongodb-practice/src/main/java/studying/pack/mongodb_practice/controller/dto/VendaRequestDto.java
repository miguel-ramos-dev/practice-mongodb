package studying.pack.mongodb_practice.controller.dto;

import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

public record VendaRequestDto(
        String cliente,
        String produto,
        Double valor,
        String status,
        Integer visualizacoes
) {
}
