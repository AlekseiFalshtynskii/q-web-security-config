package ru.b.q.web.security.config;

import java.util.function.Supplier;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.security.access.expression.SecurityExpressionRoot;
import org.springframework.security.access.expression.method.MethodSecurityExpressionOperations;
import org.springframework.security.core.Authentication;
import ru.b.q.web.security.config.implement.WebSecurityCodifierService;

public class CustomMethodSecurityExpressionRoot extends SecurityExpressionRoot implements
    MethodSecurityExpressionOperations {

  private final ObjectProvider<WebSecurityCodifierService> webSecurityCodifierServices;
  private Object filterObject;
  private Object returnObject;

  public CustomMethodSecurityExpressionRoot(
      Supplier<Authentication> authentication,
      ObjectProvider<WebSecurityCodifierService> webSecurityCodifierServices
  ) {
    super(authentication);
    this.webSecurityCodifierServices = webSecurityCodifierServices;
  }

  @SuppressWarnings("unused")
  public boolean hasAnyCodifier(String... codifiers) {
    return webSecurityCodifierServices.getObject().hasAnyCodifier(codifiers);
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
