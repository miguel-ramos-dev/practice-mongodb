package studying.pack.mongodb_practice.service.generic;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import studying.pack.mongodb_practice.service.generic.utils.GenericProperties;

import java.net.URI;

@Service
@AllArgsConstructor
public class GenericService {

    private final GenericClient genericClient;
    private final GenericProperties genericProperties;

    public Object callApiGeneric(String apiPropertie) {
        String apiUrl = apiPropertie;
        if(!apiPropertie.matches("^https?://.*")) {
            apiUrl = genericProperties.getApiUrl(apiPropertie);
        }
        URI urlApi = resolverUrl(apiUrl);
        return genericClient.callApiGeneric(urlApi);
    }

    public URI resolverUrl(String urlString) {
        return URI.create(urlString);
    }

}
