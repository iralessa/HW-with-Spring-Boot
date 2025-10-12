package org.skypro.skyshop;

import org.skypro.skyshop.model.basket.ProductBasket;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.context.annotation.SessionScope;

@SpringBootApplication
public class SkyshopApplication {

	public static void main(String[] args) {
		SpringApplication.run(SkyshopApplication.class, args);
	}
	@Bean
	@SessionScope
	public ProductBasket customProductBasket() {
		return new ProductBasket();
	}
}
