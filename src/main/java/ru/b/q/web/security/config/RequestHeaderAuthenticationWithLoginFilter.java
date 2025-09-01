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
        .map(authorization -> {
          var map = extractTokenPayloadAsMapFromAuthorization(authorization);
          if (map.containsKey(UID)) {
            return ((String) map.get(UID)).split("@")[0];
          }
          return map.get("uid"); // DBO
        })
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
