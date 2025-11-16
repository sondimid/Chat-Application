package com.example.server.config;

import com.example.server.entity.UserEntity;
import com.example.server.exception.AppException;
import com.example.server.exception.ErrorCode;
import com.example.server.exception.ResourceNotFoundException;
import com.example.server.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationProvider;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.crypto.spec.SecretKeySpec;
import java.util.List;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
@RequiredArgsConstructor
public class SecurityConfig {
    private final UserRepository userRepository;
    private final CustomJwtAuthorityConverter customJwtAuthorityConverter;
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
    private final CustomTokenResolver customTokenResolver;

    @Value("${jwt.secret}")
    String key;

   @Bean
   public PasswordEncoder passwordEncoder() {
       return new BCryptPasswordEncoder();
   }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> userRepository.findByUsername(username)
               .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

   public static final String[] publicEndpoints = {"/api/v1/user/login",
           "/api/v1/user/refresh-token", "/api/v1/user/register", "/api/v1/user/find-user", "/ws/**"
   };

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://127.0.0.1:5500","http://localhost:3000"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);
        configuration.setMaxAge(36000L);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

   @Bean
   public SecurityFilterChain filterChain(HttpSecurity http) throws exception {
       return http
               .cors(cors -> cors.configurationSource(corsConfigurationSource()))
               .csrf(AbstractHttpConfigurer::disable)
               .logout(AbstractHttpConfigurer::disable)
               .formLogin(AbstractHttpConfigurer::disable)
               .authorizeHttpRequests(
                       request -> request.requestMatchers(publicEndpoints).permitAll()
                               .anyRequest().authenticated())
               .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
               .oauth2ResourceServer(oauth2 -> oauth2
                       .jwt(jwtConfigurer -> jwtConfigurer.decoder(jwtDecoder())
                               .jwtAuthenticationConverter(customJwtAuthorityConverter))
                       .authenticationEntryPoint(customAuthenticationEntryPoint)
                       .bearerTokenResolver(customTokenResolver))
               .build();
   }

   @Bean
   public DaoAuthenticationProvider DaoAuthenticationProvider(UserDetailsService userDetailsService,
                                                               PasswordEncoder passwordEncoder) {
       DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
       provider.setPasswordEncoder(passwordEncoder);
       return provider;
   }

   @Bean
   public JwtDecoder jwtDecoder() { // decode -> converter
       return NimbusJwtDecoder.withSecretKey(new SecretKeySpec(key.getBytes(),"HmacHS256")).build();
   }

   @Bean
    public JwtAuthenticationProvider jwtAuthenticationProvider(JwtDecoder jwtDecoder) {
       JwtAuthenticationProvider provider = new JwtAuthenticationProvider(jwtDecoder);
       provider.setJwtAuthenticationConverter(customJwtAuthorityConverter);
       return provider;
   }

    @Bean
    public AuthenticationManager authenticationManager(DaoAuthenticationProvider daoProvider,
                                                       JwtAuthenticationProvider jwtProvider) {
        return new ProviderManager(List.of(daoProvider, jwtProvider));
    }

//    @Bean
//    public WebMvcConfigurer corsConfigurer() {
//        return new WebMvcConfigurer() {
//            @Override
//            public void addCorsMappings(CorsRegistry registry) {
//                registry.addMapping("/**")
//                        .allowedOrigins("http://localhost:3000")
//                        .exposedHeaders("*")
//                        .allowedMethods("*")
//                        .allowCredentials(true)
//                        .maxAge(3600);
//            }
//        };
//    }

}
