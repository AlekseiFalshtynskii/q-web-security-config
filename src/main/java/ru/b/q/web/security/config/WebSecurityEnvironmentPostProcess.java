package ru.b.q.web.security.config;

import static java.util.Objects.isNull;

import java.util.HashMap;
import java.util.stream.Stream;
import lombok.SneakyThrows;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.boot.env.PropertySourceLoader;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.core.io.ClassPathResource;

public class WebSecurityEnvironmentPostProcess implements EnvironmentPostProcessor {

  private final PropertySourceLoader propertySourceLoader = new YamlPropertySourceLoader();

  @Override
  public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
    mergeSpringAutoConfigureExclude(environment);
  }

  @SneakyThrows
  private void mergeSpringAutoConfigureExclude(ConfigurableEnvironment environment) {
    var resource = new ClassPathResource("web-security.yml");
    var propertySource = propertySourceLoader.load("spring.autoconfigure.exclude", resource).get(0);
    var mapExclude = new HashMap<String, Object>();
    Object propertyValue;
    var i = 0;
    var j = 0;
    while (true) {
      propertyValue = propertySource.getProperty(getPropertyName(i++));
      if (isNull(propertyValue)) {
        break;
      }
      mapExclude.put(getPropertyName(j++), propertyValue);
    }
    i = 0;
    var springAutoconfigureExclude = environment.getProperty("SPRING_AUTOCONFIGURE_EXCLUDE");
    if (isNull(springAutoconfigureExclude)) {
      while (true) {
        propertyValue = environment.getProperty(getPropertyName(i++));
        if (isNull(propertyValue)) {
          break;
        }
        mapExclude.put(getPropertyName(j++), propertyValue);
      }
    } else {
      var excludes = Stream.of(springAutoconfigureExclude.split(","))
          .filter(ObjectUtils::isNotEmpty)
          .toList();
      for (var value : excludes) {
        mapExclude.put(getPropertyName(j++), value);
      }
    }
    environment.getPropertySources().addFirst(new MapPropertySource("spring.autoconfigure.exclude", mapExclude));
  }

  private String getPropertyName(int n) {
    return "spring.autoconfigure.exclude[%d]".formatted(n);
  }
}
