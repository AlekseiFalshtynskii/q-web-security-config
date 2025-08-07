# Библиотека единой веб-конфигурации

#### 3.2.4

Поддерживает Spring Boot 3.3.4, JDK 21

## Описание работы

Больше нет необходимости конфигурировать spring-security\
Библиотека содержит все необходимые стандартные конфиги для сервиса

[WebSecurityConfig](src/main/java/ru/b/q/web/security/config/WebSecurityConfig.java)\
[MethodSecurityConfig](src/main/java/ru/b/q/web/security/config/MethodSecurityConfig.java)\
[CustomMethodSecurityExpressionHandler](src/main/java/ru/b/q/web/security/config/CustomMethodSecurityExpressionHandler.java)\
[CustomMethodSecurityExpressionRoot](src/main/java/ru/b/q/web/security/config/CustomMethodSecurityExpressionRoot.java)\
[RequestHeaderAuthenticationWithLoginFilter](src/main/java/ru/b/q/web/security/config/RequestHeaderAuthenticationWithLoginFilter.java)\
[TracerFilter](src/main/java/ru/b/q/web/security/config/TracerFilter.java)

#### 1. Добавить в зависимости библиотеку

~~~
implementation "ru.b.q:q-web-security-config"
~~~

#### 2. Реализовать интерфейс [WebSecurityCodifierService](src/main/java/ru/b/q/web/security/config/implement/WebSecurityCodifierService.java) (опционально)

Если в сервисе нет методов, защищенных кодификаторами - можно не реализовывать

#### 3. Если надо расширить / полностью определить свои методы

Отключить библиотечный конфиг

~~~
method-security-config:
  enabled: false
~~~

Определить полностью свой конфиг, хэндлер и рут\
[MethodSecurityConfig](src/main/java/ru/b/q/web/security/config/MethodSecurityConfig.java)\
[CustomMethodSecurityExpressionHandler](src/main/java/ru/b/q/web/security/config/CustomMethodSecurityExpressionHandler.java)\
[CustomMethodSecurityExpressionRoot](src/main/java/ru/b/q/web/security/config/CustomMethodSecurityExpressionRoot.java)

#### 4. Поддерживаемые настройки application.yml

Технический пользователь для операций по расписанию

~~~
schedule:
  q-username: ${Q_USERNAME:QSchedulerUser}
  q-token: ${Q_TOKEN:secret}
~~~
