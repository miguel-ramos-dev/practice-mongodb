package studying.pack.mongodb_practice.service.generic;

import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;
import studying.pack.mongodb_practice.controller.test_generic.GenericCallController;
import studying.pack.mongodb_practice.service.generic.utils.GenericProperties;
import studying.pack.mongodb_practice.service.generic.utils.MdcLogsUtils;

import java.net.URI;

@Service
@AllArgsConstructor
public class GenericService {

    private final GenericClient genericClient;
    private final GenericProperties genericProperties;

    private final MdcLogsUtils mdcLogsUtils;
    private static final Logger log = LoggerFactory.getLogger(GenericCallController.class);


    public Object callApiGeneric(String apiPropertie) {
        log.info("Iniciando selecao de API externa generica.");

        String apiUrl = apiPropertie;
        if(!apiPropertie.matches("^https?://.*")) {
            apiUrl = genericProperties.getApiUrl(apiPropertie);
        }
        URI urlApi = resolverUrl(apiUrl);

        return mdcLogsUtils.executeWithContext(
                "operacao",
                "CHAMANDO_API_EXTERNA",
                () -> genericClient.callApiGeneric(urlApi)
                );
    }

    public URI resolverUrl(String urlString) {
        log.info("URL selecionada = {}", urlString);
        return URI.create(urlString);
    }

}
