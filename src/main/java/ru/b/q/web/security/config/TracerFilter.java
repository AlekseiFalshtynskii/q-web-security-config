package ru.b.q.web.security.config;

import static java.util.Optional.ofNullable;
import static org.springframework.security.config.Elements.ANONYMOUS;
import static org.springframework.security.core.context.SecurityContextHolder.getContext;

import io.opentelemetry.api.trace.Span;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

public class TracerFilter extends OncePerRequestFilter {

  private static final String SAUID_X_B3_NAME = "X-B3-Sauid";
  private static final String RESPONSE_SPAN = "X-B3-LazySpand";

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
      throws ServletException, IOException {
    var sauid = ofNullable(getContext().getAuthentication()).map(Authentication::getName).orElse(ANONYMOUS);
    var traceId = Span.current().getSpanContext().getTraceId();
    var spanId = Span.current().getSpanContext().getSpanId();
    response.addHeader(SAUID_X_B3_NAME, sauid);
    response.addHeader(RESPONSE_SPAN, "LazySpan(%s/%s)".formatted(traceId, spanId));
    filterChain.doFilter(request, response);
  }
}
