package studying.pack.mongodb_practice.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.mongodb.repository.MongoRepository;
import studying.pack.mongodb_practice.domain.Venda;

import java.util.UUID;

public interface VendaRepository extends MongoRepository<Venda, UUID> {

    //Retorna dados mais nichados e limitados, bom para scroll infinito, diferente do Page.
    Slice<Venda> findByStatus(String status, Pageable pageable);

}
