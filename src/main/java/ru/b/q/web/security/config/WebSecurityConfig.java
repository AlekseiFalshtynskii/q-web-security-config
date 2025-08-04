package ru.b.q.web.security.config;

import static org.springframework.core.Ordered.HIGHEST_PRECEDENCE;
import static org.springframework.http.HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS;
import static org.springframework.http.HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.http.HttpMethod.DELETE;
import static org.springframework.http.HttpMethod.GET;
import static org.springframework.http.HttpMethod.HEAD;
import static org.springframework.http.HttpMethod.OPTIONS;
import static org.springframework.http.HttpMethod.PATCH;
import static org.springframework.http.HttpMethod.POST;
import static org.springframework.http.HttpMethod.PUT;
import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;
import static org.springframework.security.core.userdetails.User.withUsername;
import static org.springframework.web.cors.CorsConfiguration.ALL;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsByNameServiceWrapper;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationProvider;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;
import org.springframework.security.web.authentication.preauth.RequestHeaderAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
@ComponentScan(basePackageClasses = {
    MethodSecurityConfig.class,
    ScheduledAspect.class,
})
@EnableMethodSecurity
@EnableWebSecurity
public class WebSecurityConfig {

  private static final String[] NON_SECURED_RESOURCES = new String[]{
      "/actuator/**",
      "/configuration/security",
      "/configuration/ui",
      "/git-info",
      "/git-info-list",
      "/internal/**",
      "/login",
      "/swagger-resources",
      "/swagger-resources/configuration/ui",
      "/swagger-ui.html",
      "/swagger-ui*/**",
      "/tech/role-description-based-permissions",
      "/v3/api-docs*/**",
      "/webjars/**",
      "/x-tyk/*",
      "/x-tyk-config/*",
      "/x-tyk-configuration/*",
  };

  @Bean
  @Order(666)
  public SecurityFilterChain securityFilterChain(
      HttpSecurity http,
      AuthenticationConfiguration authenticationConfiguration
  ) throws Exception {
    return http
        .cors(cors -> corsConfigurationSource())
        .csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(session -> session.sessionCreationPolicy(STATELESS))
        .authorizeHttpRequests(auth -> auth
            .requestMatchers(NON_SECURED_RESOURCES).permitAll()
            .anyRequest().authenticated()
        )
        .addFilter(requestHeaderAuthenticationFilter(authenticationConfiguration.getAuthenticationManager()))
        .authenticationManager(authenticationConfiguration.getAuthenticationManager())
        .authenticationProvider(preAuthenticatedAuthenticationProvider())
        .build();
  }

  @Bean
  public FilterRegistrationBean<TracerFilter> tracerFilterRegistrationBean() {
    var bean = new FilterRegistrationBean<>(new TracerFilter());
    bean.setOrder(666);
    return bean;
  }

  @Bean
  public FilterRegistrationBean<CorsFilter> corsFilterRegistrationBean() {
    var bean = new FilterRegistrationBean<>(new CorsFilter(corsConfigurationSource()));
    bean.setOrder(HIGHEST_PRECEDENCE);
    return bean;
  }

  private CorsConfigurationSource corsConfigurationSource() {
    var config = new CorsConfiguration();
    config.addAllowedOriginPattern(ALL);
    config.addAllowedMethod(GET);
    config.addAllowedMethod(HEAD);
    config.addAllowedMethod(POST);
    config.addAllowedMethod(PUT);
    config.addAllowedMethod(PATCH);
    config.addAllowedMethod(DELETE);
    config.addAllowedMethod(OPTIONS);
    config.setAllowCredentials(false);
    config.addAllowedHeader(ALL);
    config.addExposedHeader("X-Auth-Token");
    config.addExposedHeader(AUTHORIZATION);
    config.addExposedHeader(ACCESS_CONTROL_ALLOW_ORIGIN);
    config.addExposedHeader(ACCESS_CONTROL_ALLOW_CREDENTIALS);
    var source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", config);
    return source;
  }

  private RequestHeaderAuthenticationFilter requestHeaderAuthenticationFilter(
      AuthenticationManager authenticationManager
  ) {
    var filter = new RequestHeaderAuthenticationWithLoginFilter();
    filter.setAuthenticationManager(authenticationManager);
    return filter;
  }

  @Bean
  public PreAuthenticatedAuthenticationProvider preAuthenticatedAuthenticationProvider() {
    var provider = new PreAuthenticatedAuthenticationProvider();
    provider.setPreAuthenticatedUserDetailsService(userDetailsByNameServiceWrapper());
    return provider;
  }

  private UserDetailsByNameServiceWrapper<PreAuthenticatedAuthenticationToken> userDetailsByNameServiceWrapper() {
    var wrapper = new UserDetailsByNameServiceWrapper<PreAuthenticatedAuthenticationToken>();
    wrapper.setUserDetailsService(customUserDetailsService());
    return wrapper;
  }

  private UserDetailsService customUserDetailsService() {
    return username -> withUsername(username)
        .password("")
        .authorities("N/A")
        .build();
  }
}
