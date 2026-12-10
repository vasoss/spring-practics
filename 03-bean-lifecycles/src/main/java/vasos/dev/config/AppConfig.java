package vasos.dev.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import vasos.dev.context.OperationContext;
import vasos.dev.component.AppLogger;

@Configuration
public class AppConfig {

    @Bean
    public AppLogger appLogger() {
        return new AppLogger();
    }

    @Bean
    //@Scope("prototype")
    public OperationContext operationContext() {
        return new OperationContext();
    }
}