package studying.pack.mongodb_practice.controller.venda.dto;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

public record VendaResponseDto(
        String id,
        String cliente,
        String produto,
        Double valor,
        String status,
        Integer visualizacoes,
        LocalDateTime criadoEm
) {
}
