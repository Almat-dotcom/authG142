package kz.bitlab.authG142.config;

import kz.bitlab.authG142.service.UserService;
import kz.bitlab.authG142.service.impl.UserServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public UserService userService() {
        return new UserServiceImpl();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(userService()).passwordEncoder(passwordEncoder());

        http.authorizeHttpRequests(
                        auth -> auth
                                .requestMatchers("/sign-in", "/entering","/sign-up","/registration").anonymous()
                                .requestMatchers("/css/**", "/js/**").permitAll()
//                                .requestMatchers("/al/**").hasAnyAuthority("adlsb")
//                                .requestMatchers("/posts").hasAnyAuthority("ROLE_MANAGER", "ROLE_ADMIN")
//                                .requestMatchers("/users").hasAuthority("ROLE_ADMIN")
                                .anyRequest().authenticated()
                ).formLogin(
                        login ->
                                login.loginProcessingUrl("/entering")
                                        .loginPage("/sign-in")
                                        .defaultSuccessUrl("/profile", true)
                                        .usernameParameter("user_email")
                                        .passwordParameter("user_password")
                ).logout(logout -> logout
                        .logoutSuccessUrl("/sign-in?logout")
                        .logoutUrl("/sign-out"))
                .csrf(AbstractHttpConfigurer::disable);

        return http.build();
    }
}
