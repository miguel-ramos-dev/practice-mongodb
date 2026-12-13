package studying.pack.mongodb_practice.service.generic.utils;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

@Component
@ConfigurationProperties(prefix = "spring.cloud.openfeign")
public class GenericProperties {

    //Precisa ter uma propertie com esse nome englobando todas as URLs (pq essa variavel representa ela)
    private Map<String, String> apiUrls;

    public void setApiUrls(Map<String, String> urls) {
        this.apiUrls = urls;
    }

    public String getApiUrl(String apiProperties) {
        return Optional.ofNullable(apiUrls.get(apiProperties))
                .orElseThrow(()-> new IllegalStateException("Url nao encontrada para a propriedade: "+apiProperties));
    }

}
