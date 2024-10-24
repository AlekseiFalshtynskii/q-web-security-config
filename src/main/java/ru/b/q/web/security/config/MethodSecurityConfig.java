package ru.b.q.web.security.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.access.expression.method.MethodSecurityExpressionHandler;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import ru.b.q.web.security.config.implement.HasAnyCodifierMethodHandler;

@Configuration
@ConditionalOnProperty(name = "method-security-config.enabled", havingValue = "true", matchIfMissing = true)
@EnableMethodSecurity
@RequiredArgsConstructor(onConstructor = @__(@Lazy))
public class MethodSecurityConfig {

  @Lazy
  private final HasAnyCodifierMethodHandler hasAnyCodifierMethodHandler;

  @Bean
  public MethodSecurityExpressionHandler methodSecurityExpressionHandler() {
    return new CustomMethodSecurityExpressionHandler(hasAnyCodifierMethodHandler);
  }
}
