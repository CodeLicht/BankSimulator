package com.example.frontend.security.config;

import com.example.banksim.model.CustomUserDetailsService;
import com.example.frontend.security.controlcenter.ControlCenterSecurityConfig;
import com.vaadin.flow.spring.security.VaadinSecurityConfigurer;
import com.vaadin.flow.spring.security.VaadinWebSecurity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Security configuration for the development environment.
 * <p>
 * This configuration simplifies authentication during development by:
 * <ul>
 * <li>Using a simple login view for authentication</li>
 * <li>Providing predefined test users with fixed credentials</li>
 * <li>Using an in-memory user details service with no external dependencies</li>
 * </ul>
 * </p>
 * <p>
 * This configuration is automatically activated when {@link ControlCenterSecurityConfig} is not active. It should
 * <strong>not</strong> be used in production environments, as it uses hardcoded credentials and simplified security
 * settings.
 * </p>
 * <p>
 * The predefined users are declared in the {@link SampleUsers} class.
 * </p>
 * <p>
 * This configuration integrates with Vaadin's security framework through {@link VaadinSecurityConfigurer} to provide a
 * seamless login experience in the Vaadin UI.
 * </p>
 *
 * @see BankUserDetailsService The in-memory user details service implementation
 * @see DevUser Builder for creating development test users
 * @see SampleUsers User credentials for the predefined users @Import({ VaadinAwareSecurityContextHolderStrategyConfiguration.class })
 */

@EnableWebSecurity
@Configuration
@ConditionalOnMissingBean(ControlCenterSecurityConfig.class)
class SecurityConfig extends VaadinWebSecurity{

    private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);


    private final CustomUserDetailsService userDetailsService;
    public SecurityConfig(CustomUserDetailsService userDetailsService) {
        //log.warn("Using DEVELOPMENT security configuration. This should not be used in production environments!");
        this.userDetailsService = userDetailsService;
    }

//    @Bean
//    public SecurityFilterChain securityFilterChain(CustomAuthenticationSuccessHandler handler ,HttpSecurity http) throws Exception {
//        // ➊  Подключаем Vaadin‑конфигуратор и указываем логин‑вью
//        http.with(VaadinSecurityConfigurer.vaadin(),
//                v -> v.loginView(LOGIN_PATH));          // или v.loginView(DevLoginView.class)
//
//        // ➋  Наши правила доступа
//        http
//                .formLogin(form -> form
//                        .loginPage("/login")
//                        .successHandler(handler)
//                );
//
//        return http.build();
//    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        super.configure(http);

        setLoginView(http, LoginView.class, "/main");
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // поддерживает “id{…}“…: {bcrypt}, {argon2}, …
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }


    /*@Bean
    VaadinServiceInitListener developmentLoginConfigurer() {
        return (serviceInitEvent) -> {
            if (serviceInitEvent.getSource().getDeploymentConfiguration().isProductionMode()) {
                throw new IllegalStateException(
                        "Development profile is active but Vaadin is running in production mode. This indicates a configuration error - development profile should not be used in production.");
            }
            var routeConfiguration = RouteConfiguration.forApplicationScope();
            routeConfiguration.setRoute(DevLoginView.LOGIN_PATH, DevLoginView.class);
        };
    }*/

}
