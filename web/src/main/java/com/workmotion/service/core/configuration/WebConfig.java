package com.workmotion.service.core.configuration;

import static org.springframework.http.HttpMethod.DELETE;
import static org.springframework.http.HttpMethod.GET;
import static org.springframework.http.HttpMethod.POST;
import static org.springframework.http.HttpMethod.PUT;

import com.workmotion.service.core.logging.MdcContextInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// Allow frontend to be abe to access APIs on "local" profile
@Profile({"local", "beta", "prod"})
@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

  private final FrontendConfigurations corsConfig;

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(new MdcContextInterceptor()).addPathPatterns("/**");
  }

  @Override
  public void addCorsMappings(CorsRegistry registry) {
    registry
        .addMapping("/**")
        .allowedMethods(POST.name(), GET.name(), DELETE.name(), PUT.name())
        .allowedOrigins(corsConfig.getAllowedOrigins().toArray(new String[] {}));
  }
}
