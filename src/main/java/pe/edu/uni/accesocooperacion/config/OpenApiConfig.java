package pe.edu.uni.accesocooperacion.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI accesoCooperacionOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("SI806U - Acceso Cooperacion API")
                .version("v1")
                .description("API REST para concursos, cronogramas y documentos de postulacion")
                .contact(new Contact().name("Equipo Backend")));
    }
}
