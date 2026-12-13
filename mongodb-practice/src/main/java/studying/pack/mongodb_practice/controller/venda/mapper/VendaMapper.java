package studying.pack.mongodb_practice.controller.venda.mapper;


import org.mapstruct.Mapper;
import studying.pack.mongodb_practice.controller.venda.dto.VendaRequestDto;
import studying.pack.mongodb_practice.controller.venda.dto.VendaResponseDto;
import studying.pack.mongodb_practice.domain.Venda;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VendaMapper {
    List<VendaResponseDto> toResponse(List<Venda> venda);
    VendaResponseDto toResponse(Venda venda);
    Venda toEntity(VendaRequestDto vendaRequestDto);
}
