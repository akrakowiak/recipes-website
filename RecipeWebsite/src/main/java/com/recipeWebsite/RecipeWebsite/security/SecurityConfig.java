package com.recipeWebsite.RecipeWebsite.security;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.rememberme.TokenBasedRememberMeServices;
import org.springframework.validation.Validator;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@Setter
public class SecurityConfig {
    private final RememberMeConfig rememberMeConfig;
    private final UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationConfiguration authConfig,
            Validator validator) throws Exception {

        var authFailureHandler = new LoginAuthenticationFailureHandler();
        var authManager = authConfig.getAuthenticationManager();
        var loginAuthFilter = new CustomLoginAuthenticationFilter(
                authManager, validator);
        loginAuthFilter.setAuthenticationFailureHandler(authFailureHandler);
        loginAuthFilter.setRememberMeServices(tokenBasedRememberMeServices());

        return http
                .csrf().ignoringAntMatchers("/h2-console/**").ignoringAntMatchers("/resources/**")
                .and()
                .headers().frameOptions().sameOrigin()
                .and()
                .addFilter(loginAuthFilter)
                .authorizeRequests()
                    .antMatchers("/h2-console/**").permitAll()
                    .anyRequest().permitAll()
                .and()
                .formLogin()
                    .loginPage("/login")
                    .usernameParameter("email")
                    .defaultSuccessUrl("/")
                    .permitAll()
                .and()
                .logout()
                    .logoutSuccessUrl("/")
                    .deleteCookies("JSESSIONID")
                    .invalidateHttpSession(true)
                .and()
                .rememberMe()
                    .rememberMeServices(tokenBasedRememberMeServices())
                .and()
                .build();
    }

    @Bean
    public TokenBasedRememberMeServices tokenBasedRememberMeServices() {
        var rememberMeService = new TokenBasedRememberMeServices(
                rememberMeConfig.getKey(), userDetailsService);
        rememberMeService.setTokenValiditySeconds(rememberMeConfig.getTokenValidity());
        rememberMeService.setCookieName("remember-me");
        return rememberMeService;
    }
}
