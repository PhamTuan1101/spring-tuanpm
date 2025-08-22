package com.digidinos.shopping.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    @Autowired
    private UserDetailsService userDetailsService;

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .authorizeRequests()
                .antMatchers("/login", "/resources/**", "/css/**", "/js/**","/images/**").permitAll()
                .antMatchers("/products", "/admin/**").permitAll() 
                .antMatchers("/cart/**", "/order/**").permitAll()
                .anyRequest().authenticated();
        
//        http
//        	.authorizeRequests()
//        		.antMatchers("/admin/**")
//        		.hasRole("ADMIN")
//        		.anyRequest().authenticated();
        
        http.authorizeRequests().and().formLogin()
        	.loginPage("/login")
        	.defaultSuccessUrl("/products")
        	.failureUrl("/login?error=true")
        	.usernameParameter("userName")//
			.passwordParameter("password")
			.and().logout().logoutUrl("/logout").logoutSuccessUrl("/");
        }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder());
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}