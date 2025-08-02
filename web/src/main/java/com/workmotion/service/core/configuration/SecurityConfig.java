package com.workmotion.service.core.configuration;

import com.workmotion.service.security.config.InternalApiProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.authentication.www.BasicAuthenticationEntryPoint;

// Enable all com.workmotion.security but exclude it if current profile is not dev
@Profile({"!dev"})
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

  @Autowired private InternalApiProperties internalApiProperties;

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Override
  protected void configure(AuthenticationManagerBuilder auth) throws Exception {
    var credentials = internalApiProperties.getCredentials();
    auth.inMemoryAuthentication()
        .withUser(credentials.getUser())
        .password(passwordEncoder().encode(credentials.getPassword()))
        .roles("INTERNAL");
  }

  @Override
  protected void configure(HttpSecurity http) throws Exception {
    var basicAuthEntryPoint = basicAuthenticationEntryPoint();

    http.cors()
        .and()
        .csrf()
        .disable()
        .authorizeRequests()
        .antMatchers("/actuator/**")
        .permitAll()
        .antMatchers("/api/internal/**")
        .hasAnyAuthority("ROLE_INTERNAL")
        .and()
        .httpBasic()
        .authenticationEntryPoint(basicAuthEntryPoint)
        .and()
        .authorizeRequests()
        .anyRequest()
        .authenticated()
        .and()
        .oauth2ResourceServer()
        .jwt();
  }

  private AuthenticationEntryPoint basicAuthenticationEntryPoint() {
    var entryPoint = new BasicAuthenticationEntryPoint();
    entryPoint.setRealmName("Internal");
    return entryPoint;
  }
}
