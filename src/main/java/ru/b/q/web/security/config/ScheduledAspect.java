package ru.b.q.web.security.config;

import static ru.b.q.web.security.config.WebSecurityUtils.setAuthentication;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
public class ScheduledAspect {

  private final ScheduleProperties scheduleProperties;

  @Around("@annotation(org.springframework.scheduling.annotation.Scheduled)")
  @SneakyThrows
  public Object setScheduledSecurityContext(ProceedingJoinPoint pjp) {
    setAuthentication(scheduleProperties.getQUsername(), scheduleProperties.getQToken());
    return pjp.proceed();
  }
}
