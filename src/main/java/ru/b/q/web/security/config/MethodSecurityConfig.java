package ru.b.q.web.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.expression.method.MethodSecurityExpressionHandler;
import ru.b.q.web.security.config.implement.WebSecurityCodifierService;

@Configuration
@ConditionalOnProperty(name = "method-security-config.enabled", havingValue = "true", matchIfMissing = true)
@RequiredArgsConstructor
public class MethodSecurityConfig {

  private final ObjectProvider<WebSecurityCodifierService> webSecurityCodifierServices;

  @Bean
  public MethodSecurityExpressionHandler methodSecurityExpressionHandler() {
    return new CustomMethodSecurityExpressionHandler(webSecurityCodifierServices);
  }
}
