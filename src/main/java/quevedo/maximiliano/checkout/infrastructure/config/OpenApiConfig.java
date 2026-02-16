package quevedo.maximiliano.checkout.infrastructure.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

/**
 * Configuración de OpenAPI 3.0 / Swagger para documentación automática de API REST
 * 
 * Accesible en: http://localhost:8000/swagger-ui.html
 * JSON OpenAPI: http://localhost:8000/v1/api-docs
 * YAML OpenAPI: http://localhost:8000/v1/api-docs.yaml
 */
@Configuration
@ConditionalOnClass(OpenAPI.class)
public class OpenApiConfig {

	@Bean
	public OpenAPI customOpenAPI(){
		OpenAPI openAPI = new OpenAPI()
			.info(new Info()
				.title("Checkout API")
				.version("1.0.0")
				.description("API Rest para implementación de procesos de descuentos."
					+ "Orientado a la escalabilidad y flexibilidad en la creación y aplicación"+
					"de descuentos en un proceso de checkout")
				.contact(new Contact()
					.name("Maximiliano Quevedo")
					.email("maxquevedo@gmail.com")
					.url("https://github.com/maxquevedo"))
				.license(new License()
					.name("CC BY-NC 4.0")
					.url("https://creativecommons.org/licenses/by-nc/4.0/deed.es")));
		return openAPI;
	}

	public OpenApiConfig() {
		
	}

}
