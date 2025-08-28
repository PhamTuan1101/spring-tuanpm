
package com.digidinos.shopping.service;

import com.digidinos.shopping.dao.AccountDAO;
import com.digidinos.shopping.entity.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AccountService implements UserDetailsService {


	@Autowired
	private AccountDAO accountDAO;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Account account = accountDAO.findByUser(username);
		if (account == null) {
			throw new UsernameNotFoundException("User not found: " + username);
		}
		if (!account.getActive()) {
			throw new UsernameNotFoundException("User is not active: " + username);
		}
		return User.withUsername(account.getUserName())
				.password(account.getEncryptedPassword())
				.roles(account.getUserRole().replace("ROLE_", ""))
				.build();
	}
}
