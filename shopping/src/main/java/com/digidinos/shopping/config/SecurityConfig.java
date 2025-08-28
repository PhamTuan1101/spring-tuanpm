package com.digidinos.shopping.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.digidinos.shopping.service.AccountService;

@Configuration
public class SecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	private AccountService accountService;

	@Autowired
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(accountService).passwordEncoder(passwordEncoder());
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public DaoAuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
		authProvider.setUserDetailsService(accountService);
		authProvider.setPasswordEncoder(passwordEncoder());
		return authProvider;
	}

	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.authorizeRequests()
				.antMatchers("/", "/login", "/resources/**", "/css/**", "/js/**", "/images/**").permitAll()
				.antMatchers("/products/**").permitAll()

				.antMatchers("/admin/**").hasRole("ADMIN")

				.antMatchers("/cart/**", "/order/**").hasAnyRole("USER", "ADMIN")

				.anyRequest().authenticated()

				.and()
					.exceptionHandling().accessDeniedPage("/403")

				.and()
					.formLogin()
						.loginPage("/login")
						.loginProcessingUrl("/login")
						.defaultSuccessUrl("/products", true)
						.permitAll()

				.and()
					.logout()
						.logoutUrl("/logout")
						.logoutSuccessUrl("/products")
						.permitAll();
	}
}