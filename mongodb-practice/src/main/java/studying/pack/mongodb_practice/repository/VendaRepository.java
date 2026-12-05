
package studying.pack.mongodb_practice.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import studying.pack.mongodb_practice.domain.Venda;

import java.util.List;
import java.util.UUID;

public interface VendaRepository extends MongoRepository<Venda, UUID> {

    //Retorna dados mais nichados e limitados, bom para scroll infinito, diferente do Page.
    Slice<Venda> findByStatus(String status, Pageable pageable);

    //Buscando Compras com STATUS X com valores maiores que X ORDENADO por datas mais recentes
    @Query(value ="{status: ?0, valor:  { $gt: ?1 }, }", sort = "{ criadoEm: -1 }")
    List<Venda> searchCustomSales(String status, Double valor);

    @Query(value="{valor: { $gt: ?0, $lt: ?1 } }")
    List<Venda> findByPriceRange(Double min, Double max, Sort sort);

}
