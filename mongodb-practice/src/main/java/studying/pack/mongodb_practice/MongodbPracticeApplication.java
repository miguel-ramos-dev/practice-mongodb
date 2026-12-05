package studying.pack.mongodb_practice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing //Para mongo interceptar e preencher data, por exemplo
public class MongodbPracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongodbPracticeApplication.class, args);
	}

}
