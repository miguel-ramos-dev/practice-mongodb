package studying.pack.mongodb_practice.controller.test_generic;

/*
    Controller criado com o intuito de testar uma chamada genérica de APIs.
    A ideia é pegar do properties uma URl aleatória de API e fazer uma chamada, porque vi isso no servico e decidi testar.

    FORMAS
    1. receber a propertie via REST simulando um retorno de uma lib ou de uma parametrizacao
    2. Receber a URL direta via REST simulando um retorno de uma lib, deixando o FeignClient genérico
 */

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import studying.pack.mongodb_practice.service.generic.GenericService;

@RestController
@RequestMapping("/api/v1/generic")
@AllArgsConstructor
public class GenericCallController {

    private final GenericService genericService;

    private static final Logger log = LoggerFactory.getLogger(GenericCallController.class);

    @GetMapping
    public ResponseEntity<?> callGenericApi(@RequestParam String apiPropertie, @RequestParam String protocoloTeste) {
        MDC.put("codProtocolo", protocoloTeste); //Simulando um traceId da vida ai
        Object resultApi = genericService.callApiGeneric(apiPropertie);

        MDC.clear(); //Limpando, para casos de por algum motivo na requisicao nao der um .put para sobrescrever e baguncar logs.
        return ResponseEntity.ok(resultApi);

    }


}
