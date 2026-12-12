
package com.hostel.complaint.config;

import java.util.Set;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import com.hostel.complaint.service.CustomUserDetailsService;
import com.hostel.complaint.repository.WardenRepository;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final WardenRepository wardenRepository;

    private static final Set<String> VALID_HOSTELS = Set.of(
            "Janakiammal",
            "Immaculate Mary",
            "Rosary",
            "Mother Teresa"
    );

    public SecurityConfig(
            CustomUserDetailsService userDetailsService,
            WardenRepository wardenRepository) {

        this.userDetailsService = userDetailsService;
        this.wardenRepository = wardenRepository;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http
            .authenticationProvider(authenticationProvider())

            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                    "/",
                    "/login",
                    "/register",
                    "/register/**",
                    "/css/**",
                    "/js/**",
                    "/images/**"
                ).permitAll()

                .requestMatchers("/student/**").hasRole("STUDENT")
                .requestMatchers("/staff/**").hasRole("STAFF")
                .requestMatchers("/warden/**").hasRole("WARDEN")
                .requestMatchers("/admin/**").hasRole("ADMIN")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form

                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")

                .successHandler((request, response, authentication) -> {

                    String role = authentication.getAuthorities()
                            .iterator()
                            .next()
                            .getAuthority();

                    switch (role) {

                        case "ROLE_STUDENT" -> {
                            request.getSession().removeAttribute("wardenHostel");
                            response.sendRedirect("/student/dashboard");
                        }

                        case "ROLE_STAFF" -> {
                            request.getSession().removeAttribute("wardenHostel");
                            response.sendRedirect("/staff/dashboard");
                        }

                        case "ROLE_WARDEN" -> {

                            String wardenName =
                                    request.getParameter("wardenName");

                            String hostel =
                                    request.getParameter("wardenHostel");

                            String wardenId = authentication.getName();

                            // Validate selected hostel
                            if (hostel == null ||
                                    !VALID_HOSTELS.contains(hostel.trim())) {

                                request.getSession().invalidate();
                                response.sendRedirect("/login?error=true");
                                return;
                            }

                            // Store selected hostel in session
                            request.getSession().setAttribute(
                                    "wardenHostel",
                                    hostel.trim()
                            );

                            // Update warden name
                            if (wardenName != null
                                    && !wardenName.trim().isEmpty()) {

                                wardenRepository
                                    .findByWardenId(wardenId)
                                    .ifPresent(warden -> {

                                        warden.setWardenName(
                                                wardenName.trim()
                                        );

                                        wardenRepository.save(warden);
                                    });
                            }

                            response.sendRedirect("/warden/dashboard");
                        }

                        case "ROLE_ADMIN" -> {
                            request.getSession().removeAttribute("wardenHostel");
                            response.sendRedirect("/admin/dashboard");
                        }

                        default ->
                            response.sendRedirect("/login?error=true");
                    }
                })

                .failureUrl("/login?error=true")
                .permitAll()
            )

            .logout(logout -> logout
                .logoutRequestMatcher(
                    new AntPathRequestMatcher("/logout")
                )
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )

            .sessionManagement(session -> session
                .invalidSessionUrl("/login?session=expired")
                .maximumSessions(1)
            );

        return http.build();
    }
}
