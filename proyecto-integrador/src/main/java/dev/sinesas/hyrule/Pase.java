package dev.sinesas.hyrule;

import java.security.*;
import java.security.interfaces.*;
import java.time.Instant;
import java.util.List;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import org.springframework.context.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.oauth2.core.*;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.cors.*;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
class Pase {
    static final String ISS="urn:hyrule:bazar";
    @Bean KeyPair llaves() throws GeneralSecurityException {
        var generador=KeyPairGenerator.getInstance("RSA");
        generador.initialize(2048);
        return generador.generateKeyPair();
    }
    @Bean JwtEncoder emisor(KeyPair llaves) {
        var clave=new RSAKey.Builder((RSAPublicKey)llaves.getPublic())
            .privateKey((RSAPrivateKey)llaves.getPrivate()).build();
        return new NimbusJwtEncoder(new ImmutableJWKSet<>(new JWKSet(clave)));
    }
    @Bean JwtDecoder lector(KeyPair llaves) {
        var decoder=NimbusJwtDecoder.withPublicKey((RSAPublicKey)llaves.getPublic()).build();
        decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(
            JwtValidators.createDefaultWithIssuer(ISS),
            new JwtClaimValidator<List<String>>("aud", a -> a!=null && a.contains("mercado")),
            new JwtClaimValidator<Instant>("exp", e -> e!=null)));
        return decoder;
    }
    @Bean AuthenticationManager identidades(UserDetailsService users) {
        var provider=new DaoAuthenticationProvider(users);
        provider.setPasswordEncoder(PasswordEncoderFactories.createDelegatingPasswordEncoder());
        return new ProviderManager(provider);
    }
    @Bean @Order(1)
    SecurityFilterChain productos(HttpSecurity http) throws Exception {
        CorsConfiguration cors=new CorsConfiguration();
        cors.setAllowedOrigins(List.of("http://127.0.0.1:4200"));
        cors.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
        cors.setAllowedHeaders(List.of("Content-Type","Authorization"));
        return http.securityMatcher("/productos","/productos/**","/pases")
            .cors(c -> c.configurationSource(request -> cors))
            .sessionManagement(c -> c.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // Solo JSON y Bearer explícito. La cadena original conserva CSRF y HTTP Basic.
            .csrf(c -> c.disable())
            .authorizeHttpRequests(a -> a.requestMatchers(HttpMethod.POST,"/pases").permitAll()
                .anyRequest().hasAuthority("SCOPE_bazar"))
            .oauth2ResourceServer(r -> r.jwt(withDefaults())).build();
    }
}
@RestController
class Taquilla {
    private final JwtEncoder emisor;
    private final AuthenticationManager usuarios;
    Taquilla(JwtEncoder emisor, AuthenticationManager usuarios) {
        this.emisor=emisor;
        this.usuarios=usuarios;
    }
    record Acceso(String nombre, String clave) {}
    record Entrada(String token) {}
    @PostMapping(path="/pases", consumes=MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<Entrada> entrar(@RequestBody Acceso datos) {
        if (datos.nombre()==null || datos.clave()==null) return ResponseEntity.badRequest().build();
        try {
            var identidad=usuarios.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(datos.nombre(), datos.clave()));
            var now=Instant.now();
            var claims=JwtClaimsSet.builder().issuer(Pase.ISS).subject(identidad.getName())
                .audience(List.of("mercado")).issuedAt(now).expiresAt(now.plusSeconds(600))
                .claim("scope","bazar").build();
            var token=emisor.encode(JwtEncoderParameters.from(claims)).getTokenValue();
            return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(new Entrada(token));
        } catch (org.springframework.security.core.AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
