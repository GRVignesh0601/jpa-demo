package com.tja.bank.config;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Java SpringBoot TJA Bank",
                description = "Backend APIs for TJA Bank",
                version = "v1.0",
                contact = @Contact(
                        name = "Varanasi Narendra Reddy",
                        email = "varanasivnr@gmail.com",
                        url = "https://github.com/Narireddy779"
                ),
                license = @License(
                        name = "Java SpringBoot",
                        url = "https://github.com/Narireddy779"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Bank Application TJA",
                url = "https://github.com/Narireddy779"
        )
)
public class OpenApiConfig {

}
