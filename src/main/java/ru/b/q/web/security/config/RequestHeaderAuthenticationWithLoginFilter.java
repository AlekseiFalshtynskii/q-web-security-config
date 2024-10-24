package ru.b.q.web.security.config;

import static java.util.Optional.ofNullable;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static ru.b.p.jwt.lib.util.JwtUtil.extractTokenPayloadAsMapFromAuthorization;
import static ru.b.p.jwt.lib.util.PayloadKeys.UID;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.authentication.preauth.RequestHeaderAuthenticationFilter;

public class RequestHeaderAuthenticationWithLoginFilter extends RequestHeaderAuthenticationFilter {

  @Override
  protected Object getPreAuthenticatedPrincipal(HttpServletRequest request) {
    return ofNullable(getAuthorizationHeader(request))
        .map(authorization -> (String) extractTokenPayloadAsMapFromAuthorization(authorization).get(UID))
        .map(sub -> sub.split("@")[0])
        .orElse(null);
  }

  @Override
  protected Object getPreAuthenticatedCredentials(HttpServletRequest request) {
    return ofNullable((Object) getAuthorizationHeader(request))
        .orElse(super.getPreAuthenticatedCredentials(request));
  }

  private String getAuthorizationHeader(HttpServletRequest request) {
    return request.getHeader(AUTHORIZATION);
  }
}
