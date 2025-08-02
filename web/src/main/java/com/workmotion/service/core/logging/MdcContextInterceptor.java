package com.workmotion.service.core.logging;

import com.workmotion.service.security.util.AuthenticationUtil;
import java.util.Set;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class MdcContextInterceptor implements HandlerInterceptor {

  @Override
  public boolean preHandle(
      HttpServletRequest request, HttpServletResponse response, Object handler) {
    var authentication = SecurityContextHolder.getContext().getAuthentication();

    if (authentication != null) {
      addMdc(authentication);
    }

    return true;
  }

  private void addMdc(Authentication authentication) {
    Set<String> roles = getAuthorities(authentication);

    if (roles.contains("Employees")) {
      var employeeId = (String) AuthenticationUtil.getAttribute(authentication, "employeeId");
      if (employeeId != null) {
        MDC.put("userId", employeeId);
      }
    } else {
      // TODO: add IDs to Okta
      var oktaId = (String) AuthenticationUtil.getAttribute(authentication, "uid");
      MDC.put("oktaId", oktaId);
    }
  }

  private Set<String> getAuthorities(Authentication authentication) {
    return authentication.getAuthorities().stream()
        .map(GrantedAuthority::getAuthority)
        .collect(Collectors.toSet());
  }

  @Override
  public void afterCompletion(
      HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
      throws Exception {
    MDC.clear();
  }
}
