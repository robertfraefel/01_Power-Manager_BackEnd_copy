package powerManager.Config.OpenAPI;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // TODO: Add additional allowed Origin (our project's URL and Port)
        registry.addMapping("/api/**") // Adjust the path here if necessary
                .allowedOrigins(
                        "http://localhost:4200",
                        "http://192.168.1.44:8080",
                        "http://192.168.1.44:8081",
                        "https://powermanager.lakevision.ch:8080",
                        "https://powermanager.lakevision.ch:8081",
                        "https://powermanager.lakevision.ch",
                        "https://pmbackend.lakevision.ch",
                        "https://pmbackend.lakevision.ch:8080",
                        "https://pmbackend.lakevision.ch:8081",
                        "https://pmbackend.lakevision.ch/swagger-ui/index.html#/") // Adjust allowed origins if necessary
                .allowedMethods("GET", "POST", "PUT", "DELETE"); // Adjust allowed HTTP methods if necessary
    }
}
