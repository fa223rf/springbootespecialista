package pt.example.produtosapi.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(
	info = @Info(title = "Library API", version = "v1",
		contact = @Contact(name = "Francisco", email = "fraciscof@agap2.pt", url = "libraryapi.co {}")),
	security = {@SecurityRequirement(name = "bearerAuth") })
@SecurityScheme(
	name = "bearerAuth",
	type = SecuritySchemeType.HTTP, // token vai no http
	bearerFormat = "JWT",
	scheme = "bearer",
	in = SecuritySchemeIn.HEADER) // token vai no header do http
public class OpenApiConfiguration {
}
