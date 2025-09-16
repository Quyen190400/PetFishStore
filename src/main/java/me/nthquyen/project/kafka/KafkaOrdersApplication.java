package me.nthquyen.project.kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = "me.nthquyen.project.kafka.entity")
@EnableJpaRepositories(basePackages = "me.nthquyen.project.kafka.repository")
public class KafkaOrdersApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaOrdersApplication.class, args);
	}

}
