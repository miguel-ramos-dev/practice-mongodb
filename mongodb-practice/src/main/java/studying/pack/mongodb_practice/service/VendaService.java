package studying.pack.mongodb_practice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import studying.pack.mongodb_practice.domain.Venda;

import studying.pack.mongodb_practice.repository.VendaRepository;

import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;

    public VendaService(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public Page<Venda> findAll(Pageable pageable) {
        return vendaRepository.findAll(pageable);
    }

    public Slice<Venda> findByStatus(String status, Pageable pageable) {
        return vendaRepository.findByStatus(status, pageable);
    }

    public List<Venda> findByCustomParameters(String status, Double valor) {
        return vendaRepository.searchCustomSales(status, valor);
    }

    public List<Venda> findByPriceRange(Double min, Double max) {
        Sort sort = Sort.by(Sort.Direction.DESC, "valor");
        //Essa propriedade é o campo da query

        return vendaRepository.findByPriceRange(min, max, sort);
    }

}
