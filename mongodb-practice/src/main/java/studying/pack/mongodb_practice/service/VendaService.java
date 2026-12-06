package studying.pack.mongodb_practice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import studying.pack.mongodb_practice.domain.Venda;

import studying.pack.mongodb_practice.repository.VendaRepository;
import studying.pack.mongodb_practice.repository.VendaRepositoryTemplate;

import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final VendaRepositoryTemplate vendaTemplate;


    public VendaService(VendaRepository vendaRepository, VendaRepositoryTemplate vendaTemplate) {
        this.vendaRepository = vendaRepository;
        this.vendaTemplate = vendaTemplate;
    }

    public Page<Venda> findAll(Pageable pageable) {
        return vendaRepository.findAll(pageable);
    }

    public Slice<Venda> findByStatus(String status, Pageable pageable) {
        return vendaRepository.findByStatus(status, pageable);
//        return vendaTemplate.findByStatus(status, pageable);
    }

    public List<Venda> findByCustomParameters(String status, Double valor) {
//        return vendaRepository.searchCustomSales(status, valor);
        return vendaTemplate.searchCustomSales(status, valor);
    }

    public Page<Venda> findByPriceRange(Double min, Double max, Pageable pageable) {
        //Essa propriedade é o campo da query
//        Sort sort = Sort.by(Sort.Direction.DESC,  "criadoEm");
//        return vendaRepository.findByPriceRange(min, max, sort);
        return vendaTemplate.findByPriceRange(min, max, pageable);
    }

    // CRUD OPERATIONS
    public Venda insert(Venda venda) {
        return vendaTemplate.insert(venda);
    }
    public Venda incrementAndGet(String id) {
        return vendaTemplate.incrementAndGetVisualizations(id);
    }

    public Venda update(String id, Venda venda) {
        return vendaTemplate.update(id, venda);
    }

}
