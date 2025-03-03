package ru.b.q.web.security.config;

import java.util.function.Supplier;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.aopalliance.intercept.MethodInvocation;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.security.access.expression.SecurityExpressionRoot;
import org.springframework.security.access.expression.method.DefaultMethodSecurityExpressionHandler;
import org.springframework.security.core.Authentication;
import ru.b.q.web.security.config.implement.WebSecurityCodifierService;

@Getter
@RequiredArgsConstructor
public class CustomMethodSecurityExpressionHandler extends DefaultMethodSecurityExpressionHandler {

  private final ObjectProvider<WebSecurityCodifierService> webSecurityCodifierServices;

  @Override
  public EvaluationContext createEvaluationContext(Supplier<Authentication> authentication, MethodInvocation mi) {
    var context = (StandardEvaluationContext) super.createEvaluationContext(authentication, mi);
    var root = createSecurityExpressionRoot(authentication);
    context.setRootObject(root);
    return context;
  }

  public SecurityExpressionRoot createSecurityExpressionRoot(Supplier<Authentication> authentication) {
    return new CustomMethodSecurityExpressionRoot(
        authentication,
        webSecurityCodifierServices
    );
  }
}
