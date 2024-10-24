package ru.b.q.web.security.config;

import java.util.function.Supplier;
import org.springframework.security.access.expression.SecurityExpressionRoot;
import org.springframework.security.access.expression.method.MethodSecurityExpressionOperations;
import org.springframework.security.core.Authentication;
import ru.b.q.web.security.config.implement.HasAnyCodifierMethodHandler;

public class CustomMethodSecurityExpressionRoot extends SecurityExpressionRoot implements
    MethodSecurityExpressionOperations {

  private final HasAnyCodifierMethodHandler hasAnyCodifierMethodHandler;
  private Object filterObject;
  private Object returnObject;

  public CustomMethodSecurityExpressionRoot(
      Supplier<Authentication> authentication,
      HasAnyCodifierMethodHandler hasAnyCodifierMethodHandler
  ) {
    super(authentication);
    this.hasAnyCodifierMethodHandler = hasAnyCodifierMethodHandler;
  }

  @SuppressWarnings("unused")
  public boolean hasAnyCodifier(String... codifiers) {
    return hasAnyCodifierMethodHandler.hasAnyCodifier(codifiers);
  }

  @Override
  public Object getFilterObject() {
    return this.filterObject;
  }

  @Override
  public void setFilterObject(Object obj) {
    this.filterObject = obj;
  }

  @Override
  public Object getReturnObject() {
    return this.returnObject;
  }

  @Override
  public void setReturnObject(Object obj) {
    this.returnObject = obj;
  }

  @Override
  public Object getThis() {
    return this;
  }
}
