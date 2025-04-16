package nilo.gridam.global.auth.config;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "fast-api")
@Getter
@Setter
public class FastApiConfig {
    private String endpoint;
    private String baseUrl;

    @PostConstruct
    public void init() {
        System.out.println("[DEBUG] FastAPI endpoint = " + endpoint);
        System.out.println("[DEBUG] FastAPI baseUrl = " + baseUrl);
    }
}

