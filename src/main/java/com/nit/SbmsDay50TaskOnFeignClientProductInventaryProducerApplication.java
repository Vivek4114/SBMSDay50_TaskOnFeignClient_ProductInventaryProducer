package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class SbmsDay50TaskOnFeignClientProductInventaryProducerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbmsDay50TaskOnFeignClientProductInventaryProducerApplication.class, args);
	}

}
