package dev.sinesas.hyrule;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
class Gate {
    @Bean SecurityFilterChain chain(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(a -> a
                .requestMatchers("/tienda/**","/bow","/potion","/shrines/**","/relics/**","/actuator/health").permitAll()
                .requestMatchers("/actuator/metrics/**").hasRole("ADMIN")
                .requestMatchers("/csrf","/api/**").authenticated()
                .anyRequest().denyAll())
            .httpBasic(withDefaults()).build();
    }
    @Bean UserDetailsService users(@Value("${LAB_PASSWORD:}") String password) {
        var users=new InMemoryUserDetailsManager();
        if(!password.isBlank()) {
            var encoder=PasswordEncoderFactories.createDelegatingPasswordEncoder();
            users.createUser(User.withUsername("traveler").password(encoder.encode(password))
                .roles("USER").build());
        }
        return users;
    }
}
@RestController
class Tokens {
    @GetMapping("/csrf") CsrfToken token(CsrfToken csrf) { return csrf; }
}
