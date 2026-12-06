package studying.pack.mongodb_practice.repository;

import com.mongodb.client.MongoClient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;
import studying.pack.mongodb_practice.domain.HistoricoVenda;
import studying.pack.mongodb_practice.domain.Venda;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Repository
/*
    Classe com intuito de refatorar os metodos que fiz no Repository, mas utilizando mongo template
* */
public class VendaRepositoryTemplate {

    private final MongoTemplate mongoTemplate;
    private final MongoClient mongo;

    public VendaRepositoryTemplate(MongoTemplate mongoTemplate, MongoClient mongo) {
        this.mongoTemplate = mongoTemplate;
        this.mongo = mongo;
    }

    /*
        Isso mostra como Spring usa Page por baixo dos panos.
        Ele usa .skip(para ir na pagina q vc pediu) e .size(para o intervalo da pagina) após o find.
        Ele tambem reaproveita o resultado do find para trazer count (ao inves de outra query no banco)
     */
    public Page<Venda> findByStatus(String status, Pageable pageable) {
        Criteria criteria = Criteria.where("status").eq(status);

        Query query = new Query(criteria);

        if(pageable.getSort().isUnsorted()) { //Se nao informarmos um sort la na URL
            query.with(Sort.by(Sort.Direction.DESC, "criadoEm"));
        }
        query.with(pageable);

        List<Venda> vendas = mongoTemplate.find(query, Venda.class);

        //Metodo utilizado para retornar o criterio de page, com count, limit e tal.
        return PageableExecutionUtils.getPage(
                vendas,
                pageable,
                //Conta caso o cenario 1 e 2 falhem, tendo que ir no banco contar. No cenario 1 e 2 ele usa size da propria lista ai.
                () -> mongoTemplate.count(Query.of(query).limit(-1).skip(-1), Venda.class)
        );
    }


    public Page<Venda> findByPriceRange(Double min, Double max, Pageable pageable) {
        Criteria criteria = Criteria.where("valor").gt(min).lt(max);

        Query query = new Query(criteria);
        if(pageable.getSort().isUnsorted()) {
            query.with(Sort.by(Sort.Direction.DESC, "criadoEm"));
        }
        query.with(pageable);

        List<Venda> vendas = mongoTemplate.find(query, Venda.class);

        return PageableExecutionUtils.getPage(
                vendas,
                pageable,
                () -> mongoTemplate.count(Query.of(query).limit(-1).skip(-1), Venda.class)
        );
    }

    public List<Venda> searchCustomSales(String status, Double valor) {
        Criteria criteria = Criteria.where("status").eq(status)
                .and("valor").gt(valor);

        Query query = new Query(criteria)
                .with(Sort.by(Sort.Direction.DESC, "criadoEm"))
                .limit(10);

        return mongoTemplate.find(query, Venda.class);
    }

    // =========================== CRUD OPERATIONS ==============================

    //Nenhum ganho extra ou a menos ao trazer corpo completo
    public Venda insert(Venda venda) {
        return mongoTemplate.insert(venda);
    }
    //.save() se passar id e existir retorna chave duplicada, tomar cuidado que ele sobrescreve tudo que for passado e que nao for passado.

    public void incrementVisualizations(String id) {
        Query query = new Query(Criteria.where("_id").eq(id));

        Update update = new Update()
                .inc("visualizacoes", 1);
                //.set -> setar um campo ou criar novo
                //.push("campo", "valor") para adicionar novo campo num array dentro do documento
                //.unset("campo") para remover um campo

        mongoTemplate.updateFirst(query, update, Void.class);
    }

    public Venda incrementAndGetVisualizations(String id) {
        Query query = new Query(Criteria.where("_id").eq(id));

        List<LocalDateTime> historico = new ArrayList<>();
        historico.add(LocalDateTime.now());

        Update update = new Update()
                .inc("visualizacoes", 1)
                .push("historico", historico); //Se nao existe, cria, se ja tem, incrementa

        return mongoTemplate.findAndModify(
                query,
                update,
                FindAndModifyOptions.options().returnNew(true), //devolve o atualizado
                Venda.class
        );
    }

    public Venda update(String id, Venda venda) {
        //Caso possuindo id na URL
        venda.setId(id);
        return mongoTemplate.save(venda);
    }

    // ==========================================================================


    //Espaco para uso de Aggregation para usar $match, $group, $project, etc.




}
