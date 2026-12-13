package studying.pack.mongodb_practice.service.generic;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.net.URI;

@FeignClient(
        name = "genericClient",
        url = "http://placeholder" //Precisamos disso pq spring pede, mas, se colocarmos uma URI como primeiro parametro ele ignora isso aqui.
)
public interface GenericClient {

    @GetMapping
    Object callApiGeneric(URI urlApi);

}
