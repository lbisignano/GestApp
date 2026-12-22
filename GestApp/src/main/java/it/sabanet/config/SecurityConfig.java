package it.sabanet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    //security filter chain
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                //cstf prevenisce gli attacchi ai cookie di sessione, è disabilitata per provare le collection postman
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(request ->
                        request.antMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                                .antMatchers(HttpMethod.POST).hasRole("MANAGER")
                                .antMatchers(HttpMethod.PUT).hasRole("MANAGER")
                                .antMatchers(HttpMethod.PATCH).hasRole("MANAGER")
                                .antMatchers(HttpMethod.GET).authenticated()
                                .anyRequest().authenticated()
                )
                .httpBasic();
        return http.build();
    }

    //Creazione degli utenti, uno per ogni ruolo
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder){
        UserDetails base = User.builder()
                .username("l.bisignano")
                .password(passwordEncoder.encode("base"))
                .roles("BASE")
                .build();

        UserDetails manager = User.builder()
                .username("manager")
                .password(passwordEncoder.encode("manager"))
                .roles("MANAGER")
                .build();

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(base, manager, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
