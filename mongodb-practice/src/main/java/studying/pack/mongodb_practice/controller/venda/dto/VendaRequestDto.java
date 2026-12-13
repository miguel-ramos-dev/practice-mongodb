package studying.pack.mongodb_practice.controller.venda.dto;

public record VendaRequestDto(
        String cliente,
        String produto,
        Double valor,
        String status,
        Integer visualizacoes
) {
}
