package com.CryptoLedger.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(
                new Info().title("Stock Trading API")
                        .description("Stock Trading API")
        );
//                .tags(Arrays.asList(
//                        new Tag().name("Auth Api")
//                        new Tag().name("User Api"),
//                        new Tag().name("Coin Api"),
//                        new Tag().name("Wallet Api"),
//                        new Tag().name("Payment Api"),
//                        new Tag().name("Payment Details"),
//                        new Tag().name("WatchList Api"),
//                        new Tag().name("Order Api"),
//                        new Tag().name("Asset Api"),
//                        new Tag().name("Withdrawal Api")

//                ));
    }
}
