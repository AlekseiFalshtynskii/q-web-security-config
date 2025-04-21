package ru.b.q.web.security.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import ru.b.q.yaml.YamlPropertyLoaderFactory;

@Configuration
@ConfigurationProperties(prefix = "schedule")
@PropertySource(value = "classpath:schedule.yml", factory = YamlPropertyLoaderFactory.class, encoding = "UTF-8")
@Data
public class ScheduleProperties {

  /**
   * Технический пользователь для операций по расписанию
   */
  private String qUsername;

  /**
   * Токен технического пользователя для операций по расписанию
   */
  private String qToken;
}
