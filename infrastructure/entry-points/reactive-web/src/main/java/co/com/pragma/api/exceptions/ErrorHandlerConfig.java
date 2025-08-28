package co.com.pragma.api.exceptions;

import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.boot.web.reactive.error.ErrorAttributes;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.codec.ServerCodecConfigurer;

@Configuration
public class ErrorHandlerConfig {

    @Bean
    public GlobalErrorHandler globalErrorHandler(ErrorAttributes errorAttributes,
                                                 WebProperties.Resources resources,
                                                 ApplicationContext applicationContext,
                                                 ServerCodecConfigurer codecConfigurer) {
        GlobalErrorHandler handler = new GlobalErrorHandler(errorAttributes, resources, applicationContext);
        handler.setMessageWriters(codecConfigurer.getWriters());
        handler.setMessageReaders(codecConfigurer.getReaders());
        return handler;
    }
}