package studying.pack.mongodb_practice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import studying.pack.mongodb_practice.domain.Venda;

import java.util.UUID;

public interface VendaRepository extends MongoRepository<Venda, UUID> {
}
