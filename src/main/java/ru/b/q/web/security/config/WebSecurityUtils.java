package ru.b.q.web.security.config;

import static java.util.Objects.isNull;
import static lombok.AccessLevel.PRIVATE;
import static org.springframework.security.core.context.SecurityContextHolder.getContext;
import static org.springframework.security.core.userdetails.User.withUsername;

import io.opentelemetry.api.trace.Span;
import lombok.NoArgsConstructor;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken;

@NoArgsConstructor(access = PRIVATE)
public class WebSecurityUtils {

  public static void setAuthentication(String username, String token) {
    if (isNull(getContext().getAuthentication())) {
      var user = withUsername(username)
          .password("")
          .authorities("N/A")
          .build();
      getContext().setAuthentication(new PreAuthenticatedAuthenticationToken(user, token));
    }
  }

  public static String spanString() {
    return "LazySpan(%s/%s)".formatted(
        Span.current().getSpanContext().getTraceId(),
        Span.current().getSpanContext().getSpanId()
    );
  }
}
