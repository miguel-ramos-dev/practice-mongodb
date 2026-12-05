package studying.pack.mongodb_practice.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studying.pack.mongodb_practice.controller.dto.VendaResponseDto;
import studying.pack.mongodb_practice.controller.mapper.VendaMapper;
import studying.pack.mongodb_practice.service.VendaService;

@RestController
@RequestMapping("/api/v1/vendas")
public class VendaController {

    private final VendaService vendaService;
    private final VendaMapper vendaMapper;

    public VendaController(VendaService vendaService, VendaMapper vendaMapper) {
        this.vendaService = vendaService;
        this.vendaMapper = vendaMapper;
    }

    @GetMapping
    public ResponseEntity<Page<VendaResponseDto>> findAll(Pageable pageable) {
        Page<VendaResponseDto> listVendas = vendaService.findAll(pageable)
                .map(vendaMapper::toResponse);
        return ResponseEntity.ok(listVendas);
    }

}
