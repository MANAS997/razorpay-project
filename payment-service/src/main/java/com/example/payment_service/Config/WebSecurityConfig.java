package com.example.payment_service.Config;

import com.example.common_lib.idempotency.IdempotencyFilter;
import jakarta.servlet.Filter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;

@Configuration
@RequiredArgsConstructor
public class  WebSecurityConfig {
    private final IdempotencyFilter idempotencyFilter;

    @Bean
    public FilterRegistrationBean<Filter> idempotencyFilterRegistration() {
        FilterRegistrationBean<Filter> registration = new FilterRegistrationBean<>(idempotencyFilter);
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE+2);//this filter has the highest precedence
        registration.addUrlPatterns("/*");//for every url this filter will be  executed first
        return registration;
    }
}
//to register the filter directly with servlet(tomcat container)
//org.springframework.boot.web.servlet--> google it to understand filter registration etc.
/*
@component
public class loggingFilter implements Filter{} --> like this also we can register the filter with tomcat servlet
but we created bean

@configuration and @bean for using the custom idempotency filter created from commonlib
explicitly creating the bean of this filter using the method:FilterRegistrationBean<Filter>
*/