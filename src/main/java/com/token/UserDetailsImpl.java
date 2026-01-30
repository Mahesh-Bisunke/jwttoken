package com.token;

import com.token.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.HashSet;


public class UserDetailsImpl implements UserDetails {
	
	private  User user;
	
	public UserDetailsImpl(User user) {
		this.user=user;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		HashSet<SimpleGrantedAuthority> hs=new HashSet<>();
		hs.add(new SimpleGrantedAuthority(user.getRole()));
		
		return hs;
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return user.getUsername();
	}

	@Override
	public boolean isAccountNonExpired() { //1 YRS PACKAGE
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isAccountNonLocked() { //2 MON
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() { //
		// TODO Auto-generated method stub
		return true;
	}

	@Override
	public boolean isEnabled() {  //ACCOUND DEACTIVE
		// TODO Auto-generated method stub
		return true;
	}
}
