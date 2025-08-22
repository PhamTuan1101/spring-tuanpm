
package com.digidinos.shopping.service;

import com.digidinos.shopping.dao.AccountDAO;
import com.digidinos.shopping.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AccountDAO accountDAO;

    AccountService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

	public Account login(String username, String password) {
		Account account = accountDAO.findByUser(username);
		if (account == null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}
		if (!account.getActive()) {
			throw new UsernameNotFoundException("User account is not active: " + username);
		}
		if (account != null && passwordEncoder.matches(password, account.getEncryptedPassword())) {
		    return account;
		} else {
		    return null;
		}
	}

//        return User.withUsername(account.getUserName())
//                   .password(account.getEncryptedPassword())
//                   .roles(account.getUserRole().replace("ROLE_", ""))
//                   .build();
}
