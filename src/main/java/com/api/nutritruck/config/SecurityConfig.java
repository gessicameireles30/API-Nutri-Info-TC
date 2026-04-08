package com.api.nutritruck.config;

import com.api.nutritruck.security.CustomOAuth2UserService;
import com.api.nutritruck.security.OAuth2LoginSuccessHandler;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity
@EnableMethodSecurity
@Configuration
public class SecurityConfig {

    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2LoginSuccessHandler successHandler;
    private final JwtFilter jwtFilter;

    public SecurityConfig(CustomOAuth2UserService customOAuth2UserService,
                          OAuth2LoginSuccessHandler successHandler,
                          JwtFilter jwtFilter) {
        this.customOAuth2UserService = customOAuth2UserService;
        this.successHandler = successHandler;
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        return http

                .cors(cors -> {})


                .csrf(csrf -> csrf.disable())


                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth



                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()




                        .requestMatchers("/", "/menu/**", "/oauth2/**", "/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/pratos/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/pedidos/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/reservas/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/reservas/**").authenticated()
                        .requestMatchers(HttpMethod.PUT, "/reservas/**").authenticated()


                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/funcionarios/**").hasAnyRole("FUNCIONARIO", "ADMIN")
                        .requestMatchers("/cliente/**").hasRole("CLIENTE")


                        .anyRequest().authenticated()
                )


                .oauth2Login(oauth -> oauth
                        .userInfoEndpoint(user ->
                                user.userService(customOAuth2UserService))
                        .successHandler(successHandler)
                )


                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                        })
                )





                .build();
   }
}