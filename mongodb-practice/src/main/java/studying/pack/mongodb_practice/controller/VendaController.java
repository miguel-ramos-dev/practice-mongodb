package studying.pack.mongodb_practice.controller;

import org.apache.coyote.Response;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import studying.pack.mongodb_practice.controller.dto.VendaRequestDto;
import studying.pack.mongodb_practice.controller.dto.VendaResponseDto;
import studying.pack.mongodb_practice.controller.mapper.VendaMapper;
import studying.pack.mongodb_practice.domain.Venda;
import studying.pack.mongodb_practice.service.VendaService;

import java.util.List;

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

    @GetMapping("/{status}")
    public ResponseEntity<Slice<VendaResponseDto>> findByStatus(@PathVariable String status, Pageable pageable) {
        return ResponseEntity.ok(
                vendaService.findByStatus(status, pageable)
                        .map(vendaMapper::toResponse)
        );
    }

    @GetMapping("/customSearch")
    public ResponseEntity<List<VendaResponseDto>> findByCustomParameters(@RequestParam String status, @RequestParam Double valor) {
        return ResponseEntity.ok(
                vendaMapper.toResponse(vendaService.findByCustomParameters(status, valor))
        );
    }

    @GetMapping("/prices")
    public ResponseEntity<Page<VendaResponseDto>> findByPriceRange(
            @RequestParam Double min, @RequestParam Double max, Pageable pageable) {
        return ResponseEntity.ok(
                vendaService.findByPriceRange(min, max, pageable).map(vendaMapper::toResponse)
        );
    }

    @PostMapping
    public ResponseEntity<VendaResponseDto> insert(@RequestBody VendaRequestDto vendaRequest) {
        Venda venda = vendaMapper.toEntity(vendaRequest);
        return ResponseEntity.ok(vendaMapper.toResponse(vendaService.insert(venda)));
    }

    @GetMapping("/visualizations/{id}")
    public ResponseEntity<VendaResponseDto> incrementAndGetVisualizations(@PathVariable String id) {
        return ResponseEntity.ok(vendaMapper.toResponse(vendaService.incrementAndGet(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VendaResponseDto> update(@PathVariable String id, @RequestBody VendaRequestDto vendaRequest) {
        Venda venda = vendaMapper.toEntity(vendaRequest);
        return ResponseEntity.ok(vendaMapper.toResponse(vendaService.update(id, venda)));
    }

}
